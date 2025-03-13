package TP_POO.tp02;
import java.util.Random;

public class Dice {
    private int numberSides;
    private Random rand;
    private int value;

    public Dice(int numberSides) {
        this.numberSides = numberSides > 0 ? numberSides : 1;
        this.rand = new Random();
        roll();
    }

    public void roll() {
        this.value = rand.nextInt(numberSides) + 1;
    }

    public int getValue() {
        return value;
    }

    public String toString() {
        return "Dice shows: " + value;
    }
}
