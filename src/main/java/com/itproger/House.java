package com.itproger;

/**
 * Клас House описує квартиру (будинок) з основними характеристиками.
 */
public class House {

    private int id;
    private int apartmentNumber;
    private double area;
    private int floor;
    private int numberOfRooms;
    private String street;

    /**
     * Конструктор для створення об'єкта House.
     * @param id унікальний ідентифікатор
     * @param apartmentNumber номер квартири
     * @param area площа квартири
     * @param floor поверх
     * @param numberOfRooms кількість кімнат
     * @param street вулиця
     */
    public House(int id, int apartmentNumber, double area, int floor, int numberOfRooms, String street){
        this.id = id;
        this.apartmentNumber = apartmentNumber;
        this.area = area;
        this.floor = floor;
        this.numberOfRooms = numberOfRooms;
        this.street = street;
    }

    /**
     * Перевірка, чи квартира має задану кількість кімнат.
     * @param rooms кількість кімнат для перевірки
     * @return true, якщо кількість кімнат збігається
     */
    public boolean printByRooms(int rooms) {
           return numberOfRooms == rooms;
    }
    /**
     * Перевірка, чи квартира має задану кількість кімнат
     * та знаходиться на поверсі в межах проміжку.
     * @param rooms кількість кімнат
     * @param minFloor мінімальний поверх
     * @param maxFloor максимальний поверх
     * @return true, якщо умови виконуються
     */
    public boolean printByRoomsAndFloor(int rooms, int minFloor, int maxFloor){
        return numberOfRooms == rooms && floor>=minFloor && floor<=maxFloor;
    }

    /**
     * Перевірка, чи площа квартири перевищує задану.
     * @param area площа для порівняння
     * @return true, якщо площа більша
     */
    public boolean printByArea(double area){
        return this.area>area;
    }
    /**
     * Повертає рядкове представлення об'єкта House.
     * @return інформація про квартиру
     */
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
