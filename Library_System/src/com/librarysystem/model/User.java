package com.librarysystem.model;
import javax.print.attribute.standard.Copies;
import java.util.List;
import java.util.ArrayList;

public class User {

    private final int userId;
    private final String userName;
    private final List<BookCopy> borrowedCopies;

    public User(int userId, String userName){
        this.userId = userId;
        this.userName = userName;
        this.borrowedCopies = new ArrayList<>();
    }

    public int getUserId(){

        return userId;
    }

    public String getUserName(){
        return userName;
    }

    public List<BookCopy> getBorrowedCopies(){
        return borrowedCopies; }

    public void borrowCopy(BookCopy copy){
        borrowedCopies.add(copy);

    }

    public void returnCopy(BookCopy copy){

        borrowedCopies.remove(copy);
    }

    public boolean hasBorrowedThisCopy(BookCopy copy) {
        return borrowedCopies.contains(copy);
    }

    public boolean hasBorrowedThisBook(Book book) {
        for(BookCopy copy : borrowedCopies){
            if(copy.getBook().equals(book)){
                return true;
            }
        }
        return false;
    }

    public String toString(){
        return "User{" + "userId= " + userId +
                ", userName= " + userName +
                ", borrowedCopiesCount= " + borrowedCopies.size() + '}';
    }

}
