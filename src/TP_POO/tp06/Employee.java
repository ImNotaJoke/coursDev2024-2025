package TP_POO.tp06;

import java.time.LocalDate;

public abstract class Employee {
        private String name;
        private LocalDate hiringDate;

    public Employee(String name, LocalDate hiringDate){
        this.name = name;
        this.hiringDate = hiringDate;
    }

    public String getName(){
        return this.name;
    }

    public abstract String getTitle();

    public abstract double getWages();

    public String toString(){
        return getTitle() + getWages();
    }

    public LocalDate getHiringDate() {
        return this.hiringDate;
    }

    public abstract boolean objectiveFulfilled();
}
