package com.librarysystem.model;

import java.util.ArrayList;
import java.util.List;

public class Book {

    private final String bookId;
    private final String title;
    private final String author;
    private final String edition;
    private final List<BookCopy> copies;

    public Book(String bookId, String title, String author, String edition) {
        this.bookId = bookId; //this.id -> field & id is parameter.
        this.title = title;
        this.author = author;
        this.edition = edition;
        this.copies = new ArrayList<>();

    }

    public String getBookId(){
        return bookId;
    }


    public String getTitle(){

        return title;
    }

    public String getAuthor(){
        return author;
    }
    public List<BookCopy> getCopies(){
        return copies;
    }

    public BookCopy getAvailableCopy(){
        for(BookCopy copy : copies){
            if(copy.isAvailable()){
                return copy;
            }
        }
        return null;
    }


    @Override
    public String toString() {
        return "Book{" +
                "id='" + bookId + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                '}';
    }

}


