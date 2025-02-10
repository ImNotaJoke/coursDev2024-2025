package TP_POO.tp01;
class UseBook{

    public static void main(String []args){
        Book[] biblio = new Book[3];
        biblio[0] = new Book("Mathieu", "l'evangelion", 100);
        biblio[1] = new Book("Bigard", "Les haineux dehors", 2019);
        biblio[2] = new Book("Sulivan", "je c pa", 2024);
        
        for(int i = 0; i < biblio.length; i++){
            System.out.println(biblio[i]);
        }
    }
}