package com.hostel.model;
public class Student {
 private final String usn; private String name, course, phone, room, fee;
 public Student(String usn,String name,String course,String phone,String room,String fee){this.usn=usn;this.name=name;this.course=course;this.phone=phone;this.room=room;this.fee=fee;}
 public String getUsn(){return usn;} public String getName(){return name;} public String getCourse(){return course;} public String getPhone(){return phone;} public String getRoom(){return room;} public String getFee(){return fee;}
 public void update(String n,String c,String p,String f){name=n;course=c;phone=p;fee=f;} public void assignRoom(String r){room=r;}
}
