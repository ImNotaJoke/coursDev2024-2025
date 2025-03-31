package TP_POO.tp06;

import java.time.LocalDate;

public abstract class Salesperson extends Employee{
    
    protected double turnover;
    private static double objo = 10000.0;

    public Salesperson(String name, LocalDate hiringDate, double turnover){
        super(name, hiringDate);
        this.turnover = turnover;
    }

    public double getTurnover(){
        return this.turnover;
    }

    public String toString(){
        return super.toString() + this.turnover;
    }

    public boolean objectiveFulfilled() {
        if(this.turnover >= Salesperson.objo) return true;
        else return false;
    }

}
