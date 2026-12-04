// A short function to find an HTML element by its ID.
function getElement(id) {
    return document.getElementById(id);
}

// These arrays hold the latest data received from Java.
let students = [];
let rooms = [];

// Stores the USN when a student is being edited.
let editing = null;

// Send a request to the Java server and return its JSON response.
async function api(path, options = {}) {
    const response = await fetch("/api" + path, {
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        ...options
    });

    const data = await response.json();

    if (!response.ok) {
        throw new Error(data.error || "Request failed");
    }

    return data;
}

// Convert a JavaScript object into form data for the Java server.
function formData(values) {
    return new URLSearchParams(values).toString();
}

// Safely encode a USN before adding it to a URL.
function encode(value) {
    return encodeURIComponent(value);
}

// Display a temporary message at the bottom of the page.
function showMessage(message) {
    const toast = getElement("toast");
    toast.textContent = message;
    toast.classList.remove("hidden");

    setTimeout(function () {
        toast.classList.add("hidden");
    }, 2600);
}

// Create the small Paid or Pending label shown in tables.
function feeBadge(fee) {
    return '<span class="fee ' + fee + '">' + fee + '</span>';
}

// Create table rows for a list of students.
function studentRows(list, showActions) {
    return list.map(function (student) {
        let row = "<tr>";

        row += "<td><b>" + student.name + "</b></td>";
        row += "<td>" + student.usn + "</td>";
        row += "<td>" + student.course + "</td>";
        row += "<td>" + student.phone + "</td>";
        row += "<td>" + (student.room || "Not allocated") + "</td>";
        row += "<td>" + feeBadge(student.fee) + "</td>";

        if (showActions) {
            row += "<td>";
            row += '<button class="action" data-edit="' + student.usn + '">Edit</button>';

            if (student.room) {
                row += '<button class="action" data-vacate="' + student.usn + '">Vacate</button>';
            } else {
                row += '<button class="action" data-allocate="' + student.usn + '">Allocate</button>';
            }

            row += '<button class="action" data-delete="' + student.usn + '">Delete</button>';
            row += "</td>";
        }

        row += "</tr>";
        return row;
    }).join("");
}

// Get fresh data from Java and update all parts of the webpage.
async function refresh() {
    const results = await Promise.all([
        api("/students"),
        api("/rooms")
    ]);

    students = results[0];
    rooms = results[1];

    const dashboard = await api("/dashboard");

    getElement("s-students").textContent = dashboard.students;
    getElement("s-rooms").textContent = dashboard.rooms;
    getElement("s-occupied").textContent = dashboard.occupied;
    getElement("s-vacant").textContent = dashboard.vacant;
    getElement("pending").textContent = dashboard.pendingFees;

    // Draw the occupancy bar for each room.
    getElement("occupancy").innerHTML = rooms.map(function (room) {
        const percentage = room.occupied / room.capacity * 100;

        return '<div class="occupancy-row">'
            + "<b>" + room.roomNumber + "</b>"
            + '<div class="bar"><span style="width:' + percentage + '%"></span></div>'
            + "<em>" + room.occupied + "/" + room.capacity + "</em>"
            + "</div>";
    }).join("");

    // Show the five most recently registered students.
    getElement("recent").innerHTML =
        studentRows(students.slice(-5).reverse(), false)
        || '<tr><td colspan="5">No students yet.</td></tr>';

    renderStudents();
    renderRooms();
}

// Filter students using the search box and fee-status dropdown.
function renderStudents() {
    const term = getElement("search").value.toLowerCase();
    const fee = getElement("fee-filter").value;

    const filteredStudents = students.filter(function (student) {
        const matchesFee = !fee || student.fee === fee;

        const details = [
            student.name,
            student.usn,
            student.room,
            student.course
        ].join(" ").toLowerCase();

        return matchesFee && details.includes(term);
    });

    getElement("student-rows").innerHTML =
        studentRows(filteredStudents, true)
        || '<tr><td colspan="7">No matching students.</td></tr>';
}

// Draw one card for every room.
function renderRooms() {
    getElement("room-cards").innerHTML = rooms.map(function (room) {
        const percentage = room.occupied / room.capacity * 100;

        return '<article class="room-card">'
            + "<h3>" + room.roomNumber + "</h3>"
            + "<p>" + room.type + "</p>"
            + '<div class="bar"><span style="width:' + percentage + '%"></span></div>'
            + '<div class="room-meta"><span>Occupied beds</span>'
            + "<b>" + room.occupied + " / " + room.capacity + "</b></div>"
            + '<div class="room-meta"><span>Available beds</span>'
            + "<b>" + room.available + "</b></div>"
            + "</article>";
    }).join("");
}

// Show the selected page and hide the other pages.
function showView(viewName) {
    document.querySelectorAll(".view").forEach(function (view) {
        view.classList.add("hidden");
    });

    getElement(viewName).classList.remove("hidden");

    document.querySelectorAll(".nav").forEach(function (button) {
        button.classList.toggle("active", button.dataset.view === viewName);
    });

    getElement("title").textContent =
        viewName.charAt(0).toUpperCase() + viewName.slice(1);
}

// Connect the three navigation buttons to showView().
document.querySelectorAll(".nav").forEach(function (button) {
    button.onclick = function () {
        showView(button.dataset.view);
    };
});

// Update the student table when the user searches or changes the fee filter.
getElement("search").oninput = renderStudents;
getElement("fee-filter").onchange = renderStudents;

// Build and display a popup form from a list of field descriptions.
function openModal(title, fields, initialValues = {}) {
    getElement("modal-title").textContent = title;

    getElement("fields").innerHTML = fields.map(function (field) {
        let input;

        if (field.options) {
            input = '<select name="' + field.name + '">';

            input += field.options.map(function (option) {
                const selected = initialValues[field.name] === option.value
                    ? "selected"
                    : "";

                return '<option value="' + option.value + '" ' + selected + '>'
                    + option.label + "</option>";
            }).join("");

            input += "</select>";
        } else {
            input = '<input name="' + field.name + '"'
                + ' value="' + (initialValues[field.name] || "") + '"'
                + ' placeholder="' + (field.placeholder || "") + '"'
                + (field.required ? " required" : "")
                + (field.type ? ' type="' + field.type + '"' : "")
                + ">";
        }

        const fullWidth = field.full ? "full" : "";

        return '<div class="field ' + fullWidth + '">'
            + "<label>" + field.label + "</label>"
            + input
            + "</div>";
    }).join("");

    getElement("modal").classList.remove("hidden");
}

// Hide the popup form.
function closeModal() {
    getElement("modal").classList.add("hidden");
}

getElement("close").onclick = closeModal;
getElement("cancel").onclick = closeModal;

// Open the student registration form.
getElement("add-student").onclick = function () {
    editing = null;

    const roomOptions = [
        { value: "", label: "Not allocated" }
    ];

    rooms.forEach(function (room) {
        if (room.available > 0) {
            roomOptions.push({
                value: room.roomNumber,
                label: room.roomNumber + " - " + room.available + " beds free"
            });
        }
    });

    openModal("Register student", [
        { name: "usn", label: "USN", required: true },
        { name: "name", label: "Full name", required: true },
        { name: "course", label: "Course / Branch" },
        { name: "phone", label: "Phone", type: "tel" },
        { name: "room", label: "Room allocation", options: roomOptions },
        {
            name: "fee",
            label: "Fee status",
            options: [
                { value: "Pending", label: "Pending" },
                { value: "Paid", label: "Paid" }
            ]
        }
    ]);
};

// Open the add-room form.
getElement("add-room").onclick = function () {
    openModal("Add room", [
        { name: "roomNumber", label: "Room number", required: true },
        { name: "type", label: "Room type", required: true, placeholder: "2 Sharing" },
        { name: "capacity", label: "Bed capacity", required: true, type: "number" }
    ]);
};

// Save a new student, update a student or add a room.
getElement("form").onsubmit = async function (event) {
    event.preventDefault();

    const form = event.target;
    const values = Object.fromEntries(new FormData(form));

    try {
        if (values.roomNumber) {
            await api("/rooms", {
                method: "POST",
                body: formData(values)
            });

            showMessage("Room added");
        } else if (editing) {
            delete values.usn;

            await api("/students/" + encode(editing), {
                method: "PUT",
                body: formData(values)
            });

            showMessage("Student updated");
        } else {
            await api("/students", {
                method: "POST",
                body: formData(values)
            });

            showMessage("Student registered");
        }

        closeModal();
        await refresh();

    } catch (error) {
        showMessage(error.message);
    }
};

// Handle Edit, Delete, Allocate and Vacate buttons in the student table.
document.addEventListener("click", async function (event) {
    const button = event.target;

    try {
        // Edit the selected student's details.
        if (button.dataset.edit) {
            const student = students.find(function (item) {
                return item.usn === button.dataset.edit;
            });

            editing = student.usn;

            openModal("Update student", [
                { name: "name", label: "Full name", required: true },
                { name: "course", label: "Course" },
                { name: "phone", label: "Phone" },
                {
                    name: "fee",
                    label: "Fee status",
                    options: [
                        { value: "Paid", label: "Paid" },
                        { value: "Pending", label: "Pending" }
                    ]
                }
            ], student);
        }

        // Delete the selected student after confirmation.
        if (button.dataset.delete
                && confirm("Delete this student record?")) {
            await api("/students/" + encode(button.dataset.delete), {
                method: "DELETE"
            });

            showMessage("Student deleted");
            await refresh();
        }

        // Vacate the room assigned to the selected student.
        if (button.dataset.vacate
                && confirm("Vacate this room?")) {
            await api("/students/" + encode(button.dataset.vacate) + "/vacate", {
                method: "POST",
                body: ""
            });

            showMessage("Room vacated");
            await refresh();
        }

        // Ask for a room number and allocate it to the selected student.
        if (button.dataset.allocate) {
            const freeRooms = rooms.filter(function (room) {
                return room.available > 0;
            });

            if (freeRooms.length === 0) {
                showMessage("No rooms have free beds");
                return;
            }

            const roomList = freeRooms.map(function (room) {
                return room.roomNumber;
            }).join(", ");

            const roomNumber = prompt("Available rooms: " + roomList);

            if (roomNumber) {
                await api("/students/" + encode(button.dataset.allocate) + "/allocate", {
                    method: "POST",
                    body: formData({ room: roomNumber.trim().toUpperCase() })
                });

                showMessage("Room allocated");
                await refresh();
            }
        }

    } catch (error) {
        showMessage(error.message);
    }
});

// Load the data when the page first opens.
refresh().catch(function (error) {
    showMessage(error.message);
});
