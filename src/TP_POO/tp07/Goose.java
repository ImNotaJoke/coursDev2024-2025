package TP_POO.tp07;

public class Goose extends Poultry {
    private static double priceKg = 4.0;
    private static double slaughterThreshold = 10.0;

    public Goose(int identity, double weight) {
        super(identity, weight);
    }

    public static void setPriceKg(double newPriceKg) {
        priceKg = newPriceKg;
    }

    public static void setSlaughterThreshold(double newThreshold) {
        slaughterThreshold = newThreshold;
    }

    public static double getPriceKg() {
        return priceKg;
    }

    public static double getSlaughterThreshold() {
        return slaughterThreshold;
    }

    @Override
    public double getPrice() {
        return weight * priceKg;
    }
}
