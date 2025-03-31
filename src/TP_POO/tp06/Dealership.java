package TP_POO.tp06;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Dealership {
    public static Car createCar(String brand, LocalDate onRoad, double purchasePrice, int mileage) {
        if (ChronoUnit.YEARS.between(onRoad, LocalDate.now()) >= 40) {
            return new VintageCar(brand, onRoad, purchasePrice, mileage);
        }
        return new Car(brand, onRoad, purchasePrice, mileage) {};
    }
}
