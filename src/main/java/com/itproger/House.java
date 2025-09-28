package com.itproger;

public class House {

    private int id;
    private int apartmentNumber;
    private double area;
    private int floor;
    private int numberOfRooms;
    private String street;

    public House(int id, int apartmentNumber, double area, int floor, int numberOfRooms, String street){
        this.id = id;
        this.apartmentNumber = apartmentNumber;
        this.area = area;
        this.floor = floor;
        this.numberOfRooms = numberOfRooms;
        this.street = street;
    }


    public boolean printByRooms(int rooms) {
            if (numberOfRooms == rooms) {
                return true;
        }else return false;
    }

    public boolean printByRoomsAndFloor(int rooms, int minFloor, int maxFloor){
        if (numberOfRooms == rooms && floor>=minFloor && floor<=maxFloor) {
            return true;
        }else return false;
    }

    public boolean printByArea(double area){
        if (this.area>area) {
            return true;
        }else return false;
    }

    public String toString() {
        return "House{" +
                "id=" + id +
                ", apartmentNumber=" + apartmentNumber +
                ", area=" + area +
                ", floor=" + floor +
                ", rooms=" + numberOfRooms +
                ", street='" + street + '\'' +
                '}';
    }


}
