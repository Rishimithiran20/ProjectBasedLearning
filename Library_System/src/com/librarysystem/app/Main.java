package com.librarysystem.app;
import com.librarysystem.model.Book;
import com.librarysystem.model.User;
import com.librarysystem.service.Library;

public class Main {
    public static void main(String[] args){

        Library library = new Library(); //created library (system starts)

        Book book1 = new Book(1,"Clean Code","Robert Martin");
        Book book2 = new Book(2,"Effective Java","Joshua Bloch");
        Book book3 = new Book(3,"Marketing Management", "Philip Kotler");

        //add books to library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        //create users
        User user1 = new User(101,"Rishi");
        User user2 = new User(102,"Zuckerberg");

        library.registerUser(user1);
        library.registerUser(user2);

        library.displayBooks();

        library.issueBook(1,101);

        //issuing samebook again - checking edgecase
        library.issueBook(1,102);

        library.returnBook(1,101);

        library.displayBooks();
    }
}

