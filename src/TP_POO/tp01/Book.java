package TP_POO.tp01;
class Book {

    String author;
    String title;
    int year;

    Book(String author, String title, int year) {
        this.author = author;
        this.title = title;
        this.year = year;
    }

    public String toString() {
        return "Book [author=" + author + ", title=" + title + ", year=" + year + "]";
    }


}

