package TP_POO.tp05;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> catalog;

    public Library() {
        catalog = new ArrayList<Book>();
    }
    public Book getBook(String code){
        for(int i = 0; i < catalog.size(); i++){
            if(catalog.get(i).getCode().equals(code)){
                return catalog.get(i);
            }
        }
        return null;
    }

    public boolean addBook(Book b) {
        if (catalog.contains(b)) {
            return false; 
        } else {
            catalog.add(b);
            return true; 
        }
    }
    public boolean removeBook(String aCode) {
        for (int i = 0; i < catalog.size(); i++) {
            if (catalog.get(i).getCode().equals(aCode)) {
                catalog.remove(i);
                return true;
            }
        }
        return false;
    }
    public boolean removeBook(Book b) {
        for (int i = 0; i < catalog.size(); i++) {
            if (catalog.get(i).equals(b)) {
                catalog.remove(i);
                return true;
            }
        }
        return false;
    }

    public String toString(){
        String rez = "";
        for(int i = 0; i < catalog.size(); i++){
            rez += catalog.get(i).toString() + ", ";
        }
        return rez;
    }
    
    String borrowings(){
        String rez = "";
        for(int i = 0; i < catalog.size(); i++){
            if(!catalog.get(i).isAvailable()){
                rez += catalog.get(i).toString() + ", ";
            }
        }
        return rez;
    }

    Boolean borrow(String code, int borrower){
        for(int i = 0; i < catalog.size(); i++){
            if(catalog.get(i).getCode().equals(code) && catalog.get(i).isAvailable()){
                return catalog.get(i).borrow(borrower);
            }
        }
        return false;
    }

    Boolean giveBack(String code, int borrower){
        for(int i = 0; i < catalog.size(); i++){
            if(catalog.get(i).getCode().equals(code) && !catalog.get(i).isAvailable()){
                return catalog.get(i).giveBack();
            }
        }
        return false;
    }
    
    
}
