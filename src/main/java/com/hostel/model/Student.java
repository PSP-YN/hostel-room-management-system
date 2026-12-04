package com.hostel.model;

// This class stores the details of one hostel student.
public class Student {

    // These variables belong to each Student object.
    private final String usn;
    private String name;
    private String course;
    private String phone;
    private String room;
    private String fee;

    // The constructor runs when we create a new Student object.
    public Student(String usn, String name, String course,
                   String phone, String room, String fee) {
        this.usn = usn;
        this.name = name;
        this.course = course;
        this.phone = phone;
        this.room = room;
        this.fee = fee;
    }

    // Getter methods return private values to other classes.
    public String getUsn() {
        return usn;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public String getPhone() {
        return phone;
    }

    public String getRoom() {
        return room;
    }

    public String getFee() {
        return fee;
    }

    // Change the student's editable details.
    public void update(String name, String course, String phone, String fee) {
        this.name = name;
        this.course = course;
        this.phone = phone;
        this.fee = fee;
    }

    // Store the room number assigned to this student.
    public void assignRoom(String room) {
        this.room = room;
    }
}
