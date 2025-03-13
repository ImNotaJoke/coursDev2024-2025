package TP_POO.tp03;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class UseLocalDate {
    public static void main(String[] args) {
        LocalDate d1 = LocalDate.now();
        LocalDate d2 = LocalDate.of(2000, 5, 15); // Remplace avec ta date de naissance
        System.out.println("Aujourd'hui : " + d1);
        System.out.println("Anniversaire : " + d2);

        Random rand = new Random();
        LocalDate d3 = d1.minusDays(rand.nextInt(30 * 365));
        System.out.println("Date aléatoire : " + d3);

        System.out.println("Date la plus ancienne : " + (d2.isBefore(d3) ? d2 : d3));

        System.out.println("Dans 7 jours : " + d1.plusDays(7));

        long yearsBetween = ChronoUnit.YEARS.between(d2, d1);
        System.out.println("Âge : " + yearsBetween + " ans");
    }
}

