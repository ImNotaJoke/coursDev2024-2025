package TP_POO.tp06;

import java.time.LocalDate;

public class Vendor extends Salesperson {
    private static final double PERCENTAGE = 1.20;
    private static final int BONUS = 400;

    public Vendor(String name, LocalDate hiringDate, double turnover){
        super(name, hiringDate, turnover);
    }

    public String getTitle(){
        return "Vendor";
    }

    public double getWages(){
        return turnover * PERCENTAGE + BONUS;
    }

}
