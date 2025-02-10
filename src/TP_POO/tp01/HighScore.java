package TP_POO.tp01;

public class HighScore {
    Score[] top;

    HighScore(){
        this.top = new Score[100];
    }

    HighScore(int choix){
        this.top = new Score[choix];
    }

    int getNbFreeSlot(){
        int i =0;
        while(top[i] != null) i++;
        return this.top.length - i;
    }


    public String toString(){
        int i =0;
        String res = "Top score : \n";
        while (top[i] != null) { res += top[i].toString() +" \n";}
        res += "** " + getNbFreeSlot() + " free slots";
        return res;
    }

    boolean addFirstFreeSlot(Score newscore){
        int i =0;
        while(top[i] != null) i++;
        if(i < top.length){
            top[i] = newscore;
            return true;
        }
        return false;
    }
    
}
