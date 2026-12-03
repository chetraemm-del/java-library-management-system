package com.library.repository;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;

public class BorrowRecordDTO {
    private final int id;
    private final int bookId;
    private final int memberId;
    private final LocalDate borrowedAt;
    private final LocalDate returnedAt;

    @JsonCreator
    public BorrowRecordDTO(@JsonProperty("id") int id, @JsonProperty("bookId") int bookId, @JsonProperty("memberId") int memberId, @JsonProperty("borrowedAt") LocalDate borrowedAt, @JsonProperty("returnedAt") LocalDate returnedAt ){
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowedAt = borrowedAt;
        this.returnedAt = returnedAt;
    }

    public int getId(){
        return id;
    }
    public int getBookId(){
        return bookId;
    }
    public int getMemberId(){
        return memberId;
    }
    public LocalDate getBorrowedAt(){
        return borrowedAt;
    }
    public LocalDate getReturnedAt(){
        return returnedAt;
    }
}
