package com.hostel.model;
public class Room {
 private final String number,type; private final int capacity; private int occupied;
 public Room(String n,String t,int c,int o){number=n;type=t;capacity=c;occupied=o;}
 public String getNumber(){return number;} public String getType(){return type;} public int getCapacity(){return capacity;} public int getOccupied(){return occupied;} public int getAvailable(){return capacity-occupied;}
 public boolean hasSpace(){return occupied<capacity;} public void occupy(){if(!hasSpace())throw new IllegalStateException("Room is full");occupied++;} public void vacate(){if(occupied>0)occupied--;}
}
