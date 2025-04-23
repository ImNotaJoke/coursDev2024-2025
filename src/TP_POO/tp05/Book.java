package TP_POO.tp05;

public class Book{
    private String code;
    private String title;
    private String author;
    private int publicationYear;

    //Q4
    private int borrower = 0; // 0 means not borrowed

    public Book(String code, String title, String author, int publicationYear) {
        this.code = code;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return code.equals(book.code);
    }

    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public int getPublicationYear() {
        return publicationYear;
    }
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    @Override
    public String toString() {
        return "Book [code=" + code + ", title=" + title + ", author=" + author + ", publicationYear=" + publicationYear
                + "]";
    }

    public boolean borrow(int borrower){
        if(this.borrower == 0){
            this.borrower = borrower;
            return true;
        }else{
            return false;
        }
    }

    public boolean giveBack(){
        if(this.borrower != 0){
            this.borrower = 0;
            return true;
        }else{
            return false;
        }
    }

    public boolean isAvailable(){
        return this.borrower == 0;
    }
    
}