package com.librarysystem.model;

public class BookCopy {
    private final String copyId;
    private final Book book;

    private boolean isAvailable;
    private User borrowedBy;

    public BookCopy(String copyId, Book book){
        this.copyId = copyId;
        this.book = book;
        this.isAvailable = true;
        this.borrowedBy = null;

    }

    public boolean isAvailable(){
        return isAvailable;
    }
    public String getCopyId(){
        return copyId;
    }

    public User getBorrowedBy(){
        return borrowedBy;
    }

    public Book getBook(){ return book; }

    public void borrow(User user)
    {
        if(!isAvailable){
            throw new IllegalStateException("Book copy already borrowed");
        }

        this.isAvailable = false;
        this.borrowedBy = user;
    }

    public void returnBook(User user){
        if(borrowedBy == null || !borrowedBy.equals(user)){
            throw new IllegalStateException("This user did not borrow the book.");
        }
        this.isAvailable = true;
        this.borrowedBy = null;
    }
}
