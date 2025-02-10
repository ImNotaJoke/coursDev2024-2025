package TP_POO.tp01;
class Score{
    String name;
    int score;
    String timestamp;

    
    public Score(String name, int score, String timestamp) {
        this.name = name;
        this.score = score;
        this.timestamp = timestamp;
    }


    public String toString() {return timestamp + name + "=" + score;}


}