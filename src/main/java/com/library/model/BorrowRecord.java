package com.library.model;

import java.time.LocalDate;

public class BorrowRecord {
    private final int id;
    private final Book book;
    private final Member borrowedBy;
    private final LocalDate borrowedAt;
    private LocalDate returnedAt;

    public BorrowRecord(
            int id,
            Book book,
            Member borrowedBy,
            LocalDate borrowedAt,
            LocalDate returnedAt
    ) {
        this.id = id;
        this.book = book;
        this.borrowedBy = borrowedBy;
        this.borrowedAt = borrowedAt;
        this.returnedAt = returnedAt;
    }

    public BorrowRecord(int id, Book book, Member borrowedBy) {
        this(id, book, borrowedBy, LocalDate.now(), null);
    }

    public int getId(){
        return id;
    }

    public Book getBook(){
        return book;
    }

    public Member getBorrowedBy(){
        return borrowedBy;
    }

    public LocalDate getBorrowedAt(){
        return borrowedAt;
    }

    public LocalDate getReturnedAt(){
        return returnedAt;
    }

    public void returnBook(){
        if(returnedAt != null){
            System.out.println("Book already returned!");
        }else{
            returnedAt = LocalDate.now();
        }
    }


}
