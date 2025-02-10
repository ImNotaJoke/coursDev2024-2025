package TP_POO.tp01;

public class UseBook2 {
    public static void main(String[] args){

        Book[] bibliotheque = new Book[]{
            new Book("Shakespear", "Roméo et juliette",1845),
            new Book("Sulivan Cerdan", "A la conquete de la republique",2024),
            new Book("Place" , "java et les debuts",2026),
            new Book("Phillipe Etjtebaise", "La cuisine pour les nuls", 2014),
            new Book("Caro", "La solution a tout vos probleme", 1720)
        };

        for(int i =0; i < bibliotheque.length;i++){
            System.out.println(bibliotheque[i]);
        }

        int isOldest = 0;
        for(int i = 0; i < bibliotheque.length; i++){
            if(bibliotheque[i].year < bibliotheque[isOldest].year)isOldest = i;
        }
        System.out.println("\n\nLe plus vieux livre :");
        System.out.println(bibliotheque[isOldest]);

    }
}
