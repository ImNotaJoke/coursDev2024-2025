package TP_POO.tp06;

import java.time.LocalDate;

public class UseCar {
    public static void main(String[] args) {
        Car standardCar = Dealership.createCar("Toyota", LocalDate.of(2000, 1, 1), 10000, 200000);
        Car vintageCar = Dealership.createCar("Ford", LocalDate.of(1950, 6, 15), 15000, 120000);

        System.out.println(standardCar);
        System.out.println(vintageCar);
    }
}
