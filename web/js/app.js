// Store the records received from the Java program.
let students = [];
let rooms = [];
let editingUsn = "";

function byId(id) {
    return document.getElementById(id);
}

// Send a request to Java and read the result.
async function api(path, method = "GET", values = {}) {
    const options = { method: method };
    if (method !== "GET" && method !== "DELETE") {
        options.headers = { "Content-Type": "application/x-www-form-urlencoded" };
        options.body = new URLSearchParams(values).toString();
    }

    const response = await fetch("/api" + path, options);
    const result = await response.json();
    if (!response.ok) throw new Error(result.error);
    return result;
}

function safe(value) {
    return String(value || "").replace(/[&<>"']/g, function (character) {
        return { "&": "&amp;", "<": "&lt;", ">": "&gt;", "\"": "&quot;", "'": "&#39;" }[character];
    });
}

function message(text) {
    byId("toast").textContent = text;
    byId("toast").classList.remove("hidden");
    setTimeout(function () { byId("toast").classList.add("hidden"); }, 2500);
}

function showView(name) {
    document.querySelectorAll(".view").forEach(function (view) {
        view.classList.add("hidden");
    });
    byId(name).classList.remove("hidden");
    document.querySelectorAll(".nav").forEach(function (button) {
        button.classList.toggle("active", button.dataset.view === name);
    });
    byId("title").textContent = name.charAt(0).toUpperCase() + name.slice(1);
}

document.querySelectorAll(".nav").forEach(function (button) {
    button.onclick = function () { showView(button.dataset.view); };
});

function feeBadge(fee) {
    return '<span class="fee ' + (fee === "Paid" ? "Paid" : "Pending") + '">' + safe(fee) + '</span>';
}

function studentRow(student, actions) {
    let row = "<tr><td><b>" + safe(student.name) + "</b></td>"
        + "<td>" + safe(student.usn) + "</td>"
        + "<td>" + safe(student.course) + "</td>"
        + "<td>" + safe(student.phone) + "</td>"
        + "<td>" + safe(student.room || "Not allocated") + "</td>"
        + "<td>" + feeBadge(student.fee) + "</td>";

    if (actions) {
        row += '<td><button class="action" data-edit="' + safe(student.usn) + '">Edit</button>';
        if (student.room) {
            row += '<button class="action" data-vacate="' + safe(student.usn) + '">Vacate</button>';
        } else {
            row += '<button class="action" data-allocate="' + safe(student.usn) + '">Allocate</button>';
        }
        row += '<button class="action" data-delete="' + safe(student.usn) + '">Delete</button></td>';
    }
    return row + "</tr>";
}

function renderStudents() {
    const term = byId("search").value.toLowerCase();
    const fee = byId("fee-filter").value;
    const filtered = students.filter(function (student) {
        const details = [student.name, student.usn, student.course, student.room].join(" ").toLowerCase();
        return details.includes(term) && (!fee || student.fee === fee);
    });
    byId("student-rows").innerHTML = filtered.map(function (student) {
        return studentRow(student, true);
    }).join("") || '<tr><td colspan="7">No matching students.</td></tr>';
}

function renderRooms() {
    byId("room-cards").innerHTML = rooms.map(function (room) {
        const percent = room.capacity ? room.occupied / room.capacity * 100 : 0;
        return '<article class="room-card"><h3>' + safe(room.roomNumber) + '</h3>'
            + '<p>' + safe(room.type) + '</p>'
            + '<div class="bar"><span style="width:' + percent + '%"></span></div>'
            + '<div class="room-meta"><span>Occupied beds</span><b>' + room.occupied + ' / ' + room.capacity + '</b></div>'
            + '<div class="room-meta"><span>Available beds</span><b>' + room.available + '</b></div>'
            + '<button class="action" data-room-delete="' + safe(room.roomNumber) + '">Remove room</button></article>';
    }).join("") || '<article class="panel">No rooms added yet.</article>';
}

async function refresh() {
    const data = await Promise.all([api("/students"), api("/rooms"), api("/dashboard")]);
    students = data[0];
    rooms = data[1];
    const totals = data[2];

    byId("s-students").textContent = totals.students;
    byId("s-rooms").textContent = totals.rooms;
    byId("s-occupied").textContent = totals.occupied;
    byId("s-vacant").textContent = totals.vacant;
    byId("pending").textContent = totals.pendingFees;

    byId("occupancy").innerHTML = rooms.map(function (room) {
        const percent = room.capacity ? room.occupied / room.capacity * 100 : 0;
        return '<div class="occupancy-row"><b>' + safe(room.roomNumber) + '</b>'
            + '<div class="bar"><span style="width:' + percent + '%"></span></div>'
            + '<em>' + room.occupied + '/' + room.capacity + '</em></div>';
    }).join("") || "No rooms added yet.";

    byId("recent").innerHTML = students.slice(-5).reverse().map(function (student) {
        return '<tr><td><b>' + safe(student.name) + '</b></td><td>' + safe(student.usn)
            + '</td><td>' + safe(student.course) + '</td><td>'
            + safe(student.room || "Not allocated") + '</td><td>' + feeBadge(student.fee) + '</td></tr>';
    }).join("") || '<tr><td colspan="5">No students yet.</td></tr>';

    renderStudents();
    renderRooms();
}

function openForm(title, fields, values) {
    byId("modal-title").textContent = title;
    byId("fields").innerHTML = fields.map(function (field) {
        let input;
        if (field.options) {
            input = '<select name="' + field.name + '">' + field.options.map(function (option) {
                const selected = values && values[field.name] === option.value ? " selected" : "";
                return '<option value="' + safe(option.value) + '"' + selected + '>' + safe(option.label) + '</option>';
            }).join("") + '</select>';
        } else {
            input = '<input name="' + field.name + '" placeholder="' + safe(field.placeholder || "")
                + '" type="' + (field.type || "text") + '" value="'
                + safe(values && values[field.name]) + '"' + (field.required ? " required" : "") + '>';
        }
        return '<div class="field ' + (field.full ? "full" : "") + '"><label>'
            + safe(field.label) + '</label>' + input + '</div>';
    }).join("");
    byId("modal").classList.remove("hidden");
}

function closeForm() {
    byId("modal").classList.add("hidden");
}
byId("close").onclick = closeForm;
byId("cancel").onclick = closeForm;
byId("search").oninput = renderStudents;
byId("fee-filter").onchange = renderStudents;

byId("add-student").onclick = function () {
    editingUsn = "";
    const options = [{ value: "", label: "Not allocated" }];
    rooms.forEach(function (room) {
        if (room.available > 0) options.push({ value: room.roomNumber, label: room.roomNumber + " - " + room.available + " beds free" });
    });
    openForm("Register student", [
        { name: "usn", label: "USN", required: true },
        { name: "name", label: "Full name", required: true },
        { name: "course", label: "Course / Branch" },
        { name: "phone", label: "Phone", type: "tel" },
        { name: "room", label: "Room allocation", options: options },
        { name: "fee", label: "Fee status", options: [{ value: "Pending", label: "Pending" }, { value: "Paid", label: "Paid" }] }
    ]);
};

byId("add-room").onclick = function () {
    editingUsn = "";
    openForm("Add room", [
        { name: "roomNumber", label: "Room number", required: true },
        { name: "type", label: "Room type", required: true, placeholder: "2 Sharing" },
        { name: "capacity", label: "Bed capacity", required: true, type: "number" }
    ]);
};

byId("form").onsubmit = async function (event) {
    event.preventDefault();
    const values = Object.fromEntries(new FormData(event.target));
    try {
        if (values.roomNumber) {
            await api("/rooms", "POST", values);
            message("Room added");
        } else if (editingUsn) {
            delete values.usn;
            await api("/students/" + encodeURIComponent(editingUsn), "PUT", values);
            message("Student updated");
        } else {
            await api("/students", "POST", values);
            message("Student registered");
        }
        closeForm();
        await refresh();
    } catch (error) {
        message(error.message || "Could not save the record");
    }
};

document.addEventListener("click", async function (event) {
    const button = event.target;
    try {
        if (button.dataset.roomDelete && confirm("Remove room " + button.dataset.roomDelete + "? Only empty rooms can be removed.")) {
            await api("/rooms/" + encodeURIComponent(button.dataset.roomDelete), "DELETE");
            message("Room removed");
            await refresh();
        } else if (button.dataset.edit) {
            const student = students.find(function (item) { return item.usn === button.dataset.edit; });
            editingUsn = student.usn;
            openForm("Update student", [
                { name: "name", label: "Full name", required: true },
                { name: "course", label: "Course" },
                { name: "phone", label: "Phone" },
                { name: "fee", label: "Fee status", options: [{ value: "Paid", label: "Paid" }, { value: "Pending", label: "Pending" }] }
            ], student);
        } else if (button.dataset.delete && confirm("Delete this student record?")) {
            await api("/students/" + encodeURIComponent(button.dataset.delete), "DELETE");
            message("Student deleted");
            await refresh();
        } else if (button.dataset.vacate && confirm("Vacate this room?")) {
            await api("/students/" + encodeURIComponent(button.dataset.vacate) + "/vacate", "POST");
            message("Room vacated");
            await refresh();
        } else if (button.dataset.allocate) {
            const available = rooms.filter(function (room) { return room.available > 0; });
            if (!available.length) { message("No rooms have free beds"); return; }
            const choices = available.map(function (room) { return room.roomNumber; }).join(", ");
            const room = prompt("Available rooms: " + choices);
            if (room) {
                await api("/students/" + encodeURIComponent(button.dataset.allocate) + "/allocate", "POST", { room: room.trim() });
                message("Room allocated");
                await refresh();
            }
        }
    } catch (error) {
        message(error.message || "Action could not be completed");
    }
});

if (location.hash === "#students" || location.hash === "#rooms") {
    showView(location.hash.substring(1));
}

refresh().catch(function () {
    message("Cannot connect to Java. Start HostelServer and reload this page.");
});
