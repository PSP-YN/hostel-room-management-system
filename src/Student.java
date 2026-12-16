public class Student {
    private String usn;
    private String name;
    private String course;
    private String roomNumber;

    public Student(String usn, String name, String course) {
        this.usn = usn;
        this.name = name;
        this.course = course;
        this.roomNumber = "Not Allocated";
    }

    public String getUsn() {
        return usn;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void display() {
        System.out.println(usn + "\t" + name + "\t" + course + "\t" + roomNumber);
    }
}
