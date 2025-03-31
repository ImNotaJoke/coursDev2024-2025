package TP_POO.tp06;

import java.time.LocalDate;

public class TravellingSalesperson extends Salesperson{
    
    private final double PERCENTAGE = 1.20;
    private final int BONUS = 400;

    public TravellingSalesperson(String name, LocalDate hiringDate, Double turnover){
        super(name, hiringDate, turnover);
    }

    public String getTitle(){
        return "TravellingSalesPerson";
    }

    public double getWages(){
        return turnover * PERCENTAGE + BONUS;
    }

}

