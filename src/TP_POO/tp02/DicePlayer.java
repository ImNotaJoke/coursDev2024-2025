package TP_POO.tp02;
public class DicePlayer {
    private String name;
    private int nbDiceRolls;
    private int totalValue;

    public DicePlayer(String name) {
        this.name = name;
        this.nbDiceRolls = 0;
        this.totalValue = 0;
    }

    public void play(Dice aDice) {
        aDice.roll();
        this.totalValue += aDice.getValue();
        this.nbDiceRolls++;
    }

    public void playUntil(Dice aDice, int objective) {
        while (this.totalValue < objective) {
            play(aDice);
        }
    }

    public String toString() {
        return name + ": " + totalValue + " points en " + nbDiceRolls + " coups.";
    }
}
