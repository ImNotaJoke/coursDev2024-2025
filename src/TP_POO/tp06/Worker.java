package TP_POO.tp06;

import java.time.LocalDate;

public class Worker extends Employee{

    private static final double BY_UNIT = 5;
    private int units;
    private static int objo = 1000;


    public Worker(String name, LocalDate hiringDate, int units) {
        super(name, hiringDate);
        this.units = units;
    }

    public String getTitle() {
        return "Worker";
    }

    public double getWages() {
        return units * BY_UNIT;
    }

    public String toString(){
        return super.toString();
    }

    
    public boolean objectiveFulfilled() {
        if(this.units >= Worker.objo) return true;
        else return false;
    }


}
