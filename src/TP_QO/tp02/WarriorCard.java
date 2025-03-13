package TP_QO.tp02;
/**
 * @author Cerdan Sulivvan
 * @version 1.0
 * @param name nom du guerrier
 */
public class WarriorCard {
    private String name;
    private int strength;
    private int agility;


    /**
     * Constructeur de WarriorCard.
     * @param name Nom du guerrier
     * @param strength Force du guerrier (entier positif)
     * @param agility Agilité du guerrier (entier positif)
     */ 
    public WarriorCard(String name, int strength, int agility){
        this.name = name;
        this.strength = strength;
        this.agility = agility;
    }

    /**
     * Vérifie si deux cartes sont équivalentes (même nom).
     * @param obj Objet à comparer
     * @return true si les noms sont identiques, sinon false
     */
    @Override
    public boolean equals(Object obj){
        if(this== obj) return true;
        if(obj == null) return false;
        if(getClass() != obj.getClass()) return false;
        WarriorCard other = (WarriorCard) obj;
        return this.name.equals(other.name);

    }


    /**
     * Compare la force avec une autre carte.
     * @param other Carte à comparer
     * @return 0 si égale, <0 si inférieure, >0 si supérieure
     */
    public int compareStrength(WarriorCard other) {
        return Integer.compare(this.strength, other.strength);
    }

    /**
     * Compare l'agilité avec une autre carte.
     * @param other Carte à comparer
     * @return 0 si égale, <0 si inférieure, >0 si supérieure
     */
    public int compareAgility(WarriorCard other) {
        return Integer.compare(this.agility, other.agility);
    }

    @Override
    public String toString() {
        return "WarriorCard [name=" + name + ", strength=" + strength + ", agility=" + agility + "]";
    }

    

}
