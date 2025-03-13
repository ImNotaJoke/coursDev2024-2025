package TP_POO.tp02;

public class Competitor {
    private String numberSign;
    private int time;
    private int score;

    public Competitor(int number, int score, int min, int sec) {
        if (number < 1 || number > 100 || score < 0 || score > 50 || min < 0 || min >= 60 || sec < 0 || sec >= 60) {
            this.numberSign = null;
        } else {
            this.numberSign = "No" + number;
            this.time = (min * 60) + sec;
            this.score = score;
        }
    }

    public String toString() {
        if (numberSign == null) {
            return "(-invalide-, " + score + " points, " + time + " s)";
        }
        return "(" + numberSign + "," + score + " points, " + time + " s)";
    }

    public boolean equals(Competitor other) {
        if (other == null) return false;
        return this.numberSign.equals(other.numberSign) && this.score == other.score;
    }

    public boolean isFaster(Competitor other) {
        return this.time < other.time;
    }

    public String getNumberSign() {
        return numberSign;
    }

    public int getTime() {
        return time;
    }

    public int getScore() {
        return score;
    }
}
