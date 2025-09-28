package com.itproger;

import java.util.Scanner;

/**
 * Основний клас програми для демонстрації роботи з об'єктами House.
 * Дозволяє вводити критерії та виводити відповідні квартири.
 */
public class Main {
    /**
     * Точка входу у програму.
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Масив об’єктів House
        House[] houses = {
                new House(1, 101, 45.5, 2, 2, "Шевченка"),
                new House(2, 102, 78.0, 5, 3, "Шевченка"),
                new House(3, 201, 60.3, 6, 2, "Грушевського"),
                new House(4, 202, 95.7, 9, 4, "Грушевського"),
                new House(5, 301, 120.5, 10, 3, "Бандери")
        };
        System.out.println("Метод викодить список квартир, які мають задане число кімнат:");
        System.out.println("Введіть кількість кімнат:");
        int rooms = scan.nextInt();

        for(House h : houses){
            if(h.printByRooms(rooms)){
                System.out.println(h);
            }
        }

        System.out.println();
        System.out.println("Метод викодить список квартир, які мають задане число кімнат і є на поверсі що міститься на заданому проміжку:");
        System.out.println("Введіть кількість кімнат:");
        int rooms1 = scan.nextInt();
        System.out.println("Введіть прооміжок поверхів(від меншого до більшого):");
        int minFloor = scan.nextInt();
        int maxFloor = scan.nextInt();

        for(House h : houses){
            if(h.printByRoomsAndFloor(rooms1, minFloor, maxFloor)){
                System.out.println(h);
            }
        }
        System.out.println();
        System.out.println("Метод викодить список квартир, які мають площу, що перевищує задану:");
        System.out.println("Введіть площу:");
        double area = scan.nextInt();

        for(House h : houses){
            if(h.printByArea(area)){
                System.out.println(h);
            }
        }
    }
}