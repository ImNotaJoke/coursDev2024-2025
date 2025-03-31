package TP_POO.tp06;

import java.time.LocalDate;
import java.util.ArrayList;

public class Company{
    
    private ArrayList<Employee> staff = new ArrayList<>();

    public void addEmployee(Employee epl){
        this.staff.add(epl);
    }

    public void supprEmployee(int index){
        this.staff.remove(index);
    }

    public void supprEmployee(Employee epl){
        this.staff.remove(epl);
    }
    public String toString(){
        return this.staff.toString();
    }

    public int getNbEmployee(){
        return this.staff.size();
    }

    public int getNbSalesPerson(){
        int result = 0;
        for(int i =0; i < this.staff.size(); i++){
            if(this.staff.get(i).getTitle() != "Worker"){
                result +=1;
            }
        }
        return result;
    }

    public int getNbWorker(){
        int result = 0;
        for(int i =0; i < this.staff.size(); i++){
            if(this.staff.get(i).getTitle() == "Worker"){
                result +=1;
            }
        }
        return result;
    }

    public void firing(LocalDate fatefulDate){
        int i = 0;
        while(i < this.staff.size()){
            if(this.staff.get(i).getHiringDate().isAfter(fatefulDate)){
                this.staff.remove(i);
            }else{
                i++;
            }            
        }
        
    }

    public void firing(){
        int i = 0;
        while(i < this.staff.size()){
            if(!this.staff.get(i).objectiveFulfilled()){
                this.staff.remove(i);
            }else{
                i++;
            }            
        }
    }
    
}
