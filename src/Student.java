public class Student {
    private String usn, name, course, phone, roomNumber;
    public Student(String usn, String name, String course, String phone) {
        this.usn = usn; this.name = name; this.course = course; this.phone = phone;
        this.roomNumber = "Not Allocated";
    }
    public String getUsn() { return usn; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getPhone() { return phone; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
}
