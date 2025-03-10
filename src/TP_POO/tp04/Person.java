package TP_POO.tp04;

public class Person{
    private static int nb = 0;
    private final int ID;
    private String forename;
    private String name;

    public Person(String forename, String name){
        this.forename = forename;
        this.name = name;
        this.ID = Person.nb;
        Person.nb++;
    }

    public int getID() {
        return ID;
    }

    public String getForename() {
        return forename;
    }

    public void setForename(String forename) {
        this.forename = forename;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "Person [ID=" + ID + ", forename=" + forename + ", name=" + name + "]";
    }

    public boolean equals(Object obj){
        if(obj == this) return true;
        if(obj ==  null) return false;
        if(this.getClass() != obj.getClass()) return false;
        Person other = (Person)obj;
        if(this.ID != other.ID) return false;
        return true; 
    }

    
}