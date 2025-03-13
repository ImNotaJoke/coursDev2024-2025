package TP_POO.tp02;
public class OneDicePlayerGame {
    public static void main(String[] args) {
        DicePlayer player = new DicePlayer("John");
        Dice d6 = new Dice(6);
        player.playUntil(d6, 20);
        System.out.println(player);
    }
}
