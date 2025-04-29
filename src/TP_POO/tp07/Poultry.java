package TP_POO.tp07;

public abstract class Poultry {
    protected int identity;
    protected double weight;

    protected Poultry(int identity, double weight) {
        this.identity = identity;
        this.weight = weight;
    }

    public int getIdentity() {
        return identity;
    }

    public void setIdentity(int identity) {
        this.identity = identity;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public abstract double getPrice();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [" + identity + "," + weight + "]";
    }
}