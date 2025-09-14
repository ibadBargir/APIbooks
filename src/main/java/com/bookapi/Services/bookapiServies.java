package com.bookapi.Services;

import com.bookapi.Model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class bookapiServies {

    List<Book> books = new ArrayList();

    public bookapiServies() {
        books.add(new Book(2, "Iron Man", 45, "Action"));
        books.add(new Book(1, "Avenders", 190, "Advencher"));
        books.add(new Book(5, "Thor Love and Thander", 200, "Love and Action"));
        books.add(new Book(7, "Madgaonexpres", 70, "Comedy Romcom Action"));
    }


    public List getBooks() {
        return books;
    }

    /*public Optional<Book> getBookById(int id){
       return books.stream().filter(
               b -> b.getId() == id ).findFirst();

       //Steeem
    }*/


    public Book getbookById(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public void addbook(Book book) {
        books.add(book);

    }

    public void updatebook(int id , Book book) {

        for (int i =0; i < books.size(); i++){
            if (books.get(i).getId() == id){
                books.set(i , book);
                return;
            }
        }
    }

    public void deletebook(int id){
        books.remove(id);
    }
}