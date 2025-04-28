package TP_POO.tp06;

import java.time.LocalDate;

class VintageCar extends Car {
    //private static final double TEMPORAL_DROP_RATE = 0.0;

    public VintageCar(String brand, LocalDate onRoad, double purchasePrice, LocalDate onSale, double salePrice, int mileage) {
        super(brand, onRoad, purchasePrice, onSale, salePrice, mileage);
    }

    public VintageCar(String brand, LocalDate onRoad, double purchasePrice, int mileage) {
        super(brand, onRoad, purchasePrice, mileage);
    }

    public double computeDropRate() {
        return (getMileage() / 1000.0) * getMileageDropRate();
    }
    
}
