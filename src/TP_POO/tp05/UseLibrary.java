package TP_POO.tp05;

public class UseLibrary {

    //Q3
    
    public static void main(String[] args) {
        // Création de la bibliothèque
        Library library = new Library();

        // Création de livres
        Book book1 = new Book("H2G2", "The Hitchhiker’s Guide to the Galaxy", "D. Adams", 1979);
        Book book2 = new Book("FLTL", "Flatland", "E.Abbott, Abbott", 1884);
        Book book3 = new Book("REU", "The Restaurant at the End of the Universe", "D. Adams", 1980);

        // Ajout des livres à la bibliothèque
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Recherche d'un livre par sa cote
        System.out.println("A specific book:");
        System.out.println(library.getBook("H2G2"));

        // Affichage du catalogue de la bibliothèque
        System.out.println("Display of the library:");
        System.out.println(library.toString());


    //Q6
        System.out.println("Borrowings list");
        System.out.println("Initially -->" + library.borrowings());

        System.out.println(book1.borrow(42) + "-->" + book1.toString() + "--42");
        System.out.println(book1.borrow(404) + "-->" + book1.toString() + "--42");
        System.out.println(book3.borrow(404) + "-->" + book1.toString() + "(" + book3.toString() + ")--404");
        System.out.println(book2.borrow(42) + "-->" + book1.toString() + "(" + book2.toString() + ")--42" +
                "(" + book3.toString() + ")--404");
    }
}
