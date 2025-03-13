package TP_POO.tp03;

public class Card {
    private Color color;
    private Rank rank;

    public Card(Color color, Rank rank) {
        this.color = color;
        this.rank = rank;
    }

    public Card(String color, String rank) {
        this.color = Color.valueOf(color.toUpperCase());
        this.rank = Rank.valueOf(rank.toUpperCase());
    }

    public Color getColor() {
        return color;
    }

    public Rank getRank() {
        return rank;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Card card = (Card) obj;
        return color == card.color && rank == card.rank;
    }

    public String toString() {
        return rank + " of " + color;
    }
}
