package TP_POO.tp02;
public class UseDice {
    public static void main(String[] args) {
        Dice d6 = new Dice(6);
        for (int i = 0; i < 20; i++) {
            d6.roll();
            System.out.println(d6);
        }

        Dice d10 = new Dice(10);
        for (int i = 0; i < 20; i++) {
            d10.roll();
            System.out.println(d10);
        }
    }
}
