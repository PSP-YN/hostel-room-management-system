public class Student {
    private String usn;
    private String name;
    private String course;
    private String phone;
    private String roomNumber;
    private String fee;

    public Student(String usn, String name, String course) {
        this(usn, name, course, "", "Pending");
    }

    public Student(String usn, String name, String course, String phone, String fee) {
        this.usn = usn;
        this.name = name;
        this.course = course;
        this.phone = phone;
        this.fee = fee;
        this.roomNumber = "";
    }

    public String getUsn() { return usn; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getPhone() { return phone; }
    public String getRoomNumber() { return roomNumber; }
    public String getFee() { return fee; }

    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setFee(String fee) { this.fee = fee; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public void display() {
        System.out.println(usn + "\t" + name + "\t" + course + "\t"
                + (roomNumber.isEmpty() ? "Not Allocated" : roomNumber));
    }
}
