package com.librarysystem.service;
import java.util.List;
import java.util.ArrayList;
import com.librarysystem.model.User;
import com.librarysystem.model.Book;
import com.librarysystem.model.BookCopy;

public class Library{

    private List<Book> books;
    private List<User> users;

    public Library(){
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }
    public void addBook(Book book){
        books.add(book); //Add a new book to library
    }

    public void registerUser(User user){
        users.add(user); //register a new user
    }

    public void issueBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        /*if (book == null) {
            System.out.println("Book is not found");
        } else if (user == null) {
            System.out.println("User is not found");
        } */
        if (book == null || user == null) {
            throw new IllegalArgumentException("Invalid book or user");
        }

        if(user.hasBorrowedThisBook(book)){
            throw new IllegalStateException("the user has already borrowed this Book");
        }

        BookCopy copy = book.getAvailableCopy();

        if(copy == null)
        {
            throw new IllegalStateException("No available copies");
        }


            copy.borrow(user);
            user.borrowCopy(copy);

            System.out.println("Book issued successfully!");


    }



    public void returnBook(String copyId, int userId){

            BookCopy copy = findCopyById(copyId);
            User user = findUserById(userId);
            if(copy == null || user == null){
                throw new IllegalStateException("Invalid copy or user");
            }
            if(!user.hasBorrowedThisCopy(copy)){
                throw new IllegalStateException("User did not borrow this copy");
            }
            copy.returnBook(user);
            user.returnCopy(copy);

            System.out.println("Book returned successfully");
    }


    public void displayBooks(){
        for(Book book: books)
        {
            System.out.println(book);
            for(BookCopy copy: book.getCopies()){
                System.out.println(" Copy: " + copy.getCopyId() +
                                   ", Available: " + copy.isAvailable());

            }
        }
    }


    //Helper Method - find book by bookId
    private Book findBookById(int bookId){
        for(Book book: books)
        {
            if(book.getBookId().equals(bookId))
                return book;
        }
        return null;
    }

    //Helper Method - find user by userId
    private User findUserById(int userId){
        for(User user: users){
            if(user.getUserId()== userId)
                return user;
        }
        return null;
    }

    private BookCopy findCopyById(String copyId){
        for(Book book: books){
            for(BookCopy copy : book.getCopies()){
                if(copy.getCopyId().equals(copyId)){
                    return copy;
                }

            }
        }
        return null;
    }

}
