package TP_POO.tp05;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> catalog;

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

    @Override
    public String toString() {
        return "Library [catalog=" + catalog + "]";
    }
    
    
}
