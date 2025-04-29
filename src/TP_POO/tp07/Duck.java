package TP_POO.tp07;

public class Duck extends Poultry {
    private static double priceKg = 1.5;
    private static double slaughterThreshold = 5.0;

    public Duck(int identity, double weight) {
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
