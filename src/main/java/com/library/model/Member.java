package com.library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {
    private final int id;
    private String name;
    private String email;
    private final List<Book> booksBorrowed;

    public Member(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.booksBorrowed = new ArrayList<>();
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public List<Book> getBooksBorrowed(){
        return Collections.unmodifiableList(booksBorrowed);
    }
    public void setName(String name){
        this.name = name;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public boolean borrowBook(Book book){
        if (book == null) {
            System.out.println("Invalid book!");
            return false;
        }
        if(booksBorrowed.size() >= 3){
            System.out.println("You only can borrow 3 books");
            return false;
        }
        if(booksBorrowed.contains(book)){
            System.out.println("Book already borrowed!");
            return false;
        }
        if(book.borrowBook()){
            booksBorrowed.add(book);
            return true;
        }else{
            System.out.println("Book is not available!");
            return false;
        }


    }

    public void returnBook(Book book){
        if(book == null){
            System.out.println("Invalid book!");
            return;
        }
        if(!booksBorrowed.contains(book)){
            System.out.println("Member does not borrowed this book!");
        }else{
            booksBorrowed.remove(book);
            book.returnBook();
        }
    }
    public void restoreBorrowedBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        if (!booksBorrowed.contains(book)) {
            booksBorrowed.add(book);
        }
    }

    @Override
    public String toString() {
        return "Member ID: " + id +
                "\nName: " + name +
                "\nEmail: " + email +
                "\nBooks Borrowed: " + booksBorrowed.size();
    }

    public static void main(String[] args) {
        Book book1 = new Book(1, "Clean Code", "Robert Martin");
        Member member1 = new Member(1, "Dara", "dara@gmail.com");
        Member member2 = new Member(2, "Sok", "sok@gmail.com");

        member1.borrowBook(book1);
        member2.borrowBook(book1);
        System.out.println(member1.getBooksBorrowed());
        System.out.println(member1);
    }
}
