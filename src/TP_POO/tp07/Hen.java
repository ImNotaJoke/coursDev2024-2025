package TP_POO.tp07;

public class Hen extends Poultry {
    private static double priceKg = 1.0;
    private static double slaughterThreshold = 3.5;

    public Hen(int identity, double weight) {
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
