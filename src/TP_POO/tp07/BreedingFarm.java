package TP_POO.tp07;

import java.util.*;

public class BreedingFarm implements IForceFeeding {
    private Collection<Poultry> beasts;
    private int maxSize;

    public BreedingFarm() {
        this(200);
    }

    public BreedingFarm(int maxSize) {
        this.maxSize = maxSize;
        beasts = new ArrayList<>();
    }

    public void add(Poultry beast) {
        if (beasts.size() < maxSize) {
            beasts.add(beast);
        }
    }

    public int getFarmSize() {
        return beasts.size();
    }

    public int getNbDuck() {
        int count = 0;
        for (Poultry p : beasts) {
            if (p instanceof Duck) {
                count++;
            }
        }
        return count;
    }

    public Poultry search(int identity) {
        for (Poultry p : beasts) {
            if (p.getIdentity() == identity) {
                return p;
            }
        }
        return null;
    }

    public Duck getDuck(int i) {
        int count = 0;
        for (Poultry p : beasts) {
            if (p instanceof Duck) {
                if (count == i) {
                    return (Duck)p;
                }
                count++;
            }
        }
        return null;
    }

    public void updateWeight(int identity, double weight) {
        Poultry p = search(identity);
        if (p != null) {
            p.setWeight(weight);
        }
    }

    public double potentialProfit() {
        double profit = 0.0;
        for (Poultry p : beasts) {
            if ((p instanceof Duck && p.getWeight() >= Duck.getSlaughterThreshold()) ||
                (p instanceof Hen && p.getWeight() >= Hen.getSlaughterThreshold()) ||
                (p instanceof Goose && p.getWeight() >= Goose.getSlaughterThreshold())) {
                profit += p.getPrice();
            }
        }
        return profit;
    }

    public List<Poultry> slaughtering() {
        List<Poultry> toSlaughter = new ArrayList<>();
        Iterator<Poultry> it = beasts.iterator();
        while (it.hasNext()) {
            Poultry p = it.next();
            if ((p instanceof Duck && p.getWeight() >= Duck.getSlaughterThreshold()) ||
                (p instanceof Hen && p.getWeight() >= Hen.getSlaughterThreshold()) ||
                (p instanceof Goose && p.getWeight() >= Goose.getSlaughterThreshold())) {
                toSlaughter.add(p);
                it.remove();
            }
        }
        return toSlaughter;
    }

    @Override
    public double potentialLuxuryProfit() {
        double profit = 0.0;
        for (Poultry p : beasts) {
            if (p instanceof Duck || p instanceof Goose) {
                profit += p.getPrice() * 2;
            } else {
                profit += p.getPrice();
            }
        }
        return profit;
    }

    @Override
    public String toString() {
        return beasts.toString();
    }
}
