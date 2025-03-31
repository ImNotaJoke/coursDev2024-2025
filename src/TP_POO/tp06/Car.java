package TP_POO.tp06;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

abstract class Car {
    private static final double TEMPORAL_DROP_RATE = 0.001;
    private static final double MILEAGE_DROP_RATE = 0.002;
    private final String brand;
    private final LocalDate onRoad;
    private final double purchasePrice;
    private LocalDate onSale;
    private double salePrice;
    private int mileage;

    public Car(String brand, LocalDate onRoad, double purchasePrice, LocalDate onSale, double salePrice, int mileage) {
        this.brand = brand;
        this.onRoad = onRoad;
        this.purchasePrice = purchasePrice;
        this.onSale = onSale;
        this.salePrice = salePrice;
        this.mileage = mileage;
    }

    public Car(String brand, LocalDate onRoad, double purchasePrice, int mileage) {
        this(brand, onRoad, purchasePrice, LocalDate.now(), purchasePrice, mileage);
    }

    public String getBrand() { return brand; }
    public LocalDate getOnRoad() { return onRoad; }
    public double getPurchasePrice() { return purchasePrice; }
    public LocalDate getOnSale() { return onSale; }
    public int getMileage() { return mileage; }
    public static double getTemporalDropRate() { return TEMPORAL_DROP_RATE; }
    public static double getMileageDropRate() { return MILEAGE_DROP_RATE; }

    private void setSalePrice(double salePrice) {
        this.salePrice = Math.max(salePrice, 0);
    }

    public double computeDropRate() {
        long monthsOnRoad = ChronoUnit.MONTHS.between(onRoad, LocalDate.now());
        double ageDrop = monthsOnRoad * TEMPORAL_DROP_RATE;
        double mileageDrop = (mileage / 1000.0) * MILEAGE_DROP_RATE;
        return ageDrop + mileageDrop;
    }

    public void priceEstimation() {
        double dropRate = computeDropRate();
        setSalePrice(purchasePrice * (1 - dropRate));
    }

    public double getSalePrice() {
        priceEstimation();
        return salePrice;
    }

    @Override
    public String toString() {
        return "Car [" + brand + ", " + onRoad + ", " + mileage + " km, " + salePrice + " euros]";
    }
}