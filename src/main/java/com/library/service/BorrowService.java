package com.library.service;



import com.library.model.Book;
import com.library.model.BorrowRecord;
import com.library.model.Member;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BorrowService {
    private final LibraryService libraryService;
    private final List<BorrowRecord> borrowRecords = new ArrayList<>();
    private int nextRecordId = 1;

    public BorrowService(LibraryService libraryService){
        this.libraryService = libraryService;
    }

    public void borrowBook(int memberId, int bookId){
        Member member = libraryService.findMemberById(memberId);
        if(member == null){
            return ;
        }
        Book book = libraryService.findBookById(bookId);
        if(book == null){
            return;
        }
        if (!member.borrowBook(book)) {
            return;
        }
        BorrowRecord record = new BorrowRecord(
                nextRecordId,
                book,
                member
        );
        borrowRecords.add(record);
        nextRecordId++;
        System.out.println("Book borrowed successfully!");
    }
    private BorrowRecord findActiveBorrowRecord(int memberId, int bookId){
        for(BorrowRecord record : borrowRecords){
            if(record.getBook().getId() == bookId && record.getBorrowedBy().getId() == memberId && record.getReturnedAt()== null){
                return record;
            }
        }
        return null;
    }

    public void returnBook(int memberId , int bookId){
        Member member = libraryService.findMemberById(memberId);
        if(member == null){
            return;
        }

        Book book = libraryService.findBookById(bookId);
        if(book == null) {
            return;
        }

        BorrowRecord record = findActiveBorrowRecord(memberId, bookId);

        if(record == null){
            System.out.println("No active borrowing record found!");
            return;
        }

        member.returnBook(book);
        record.returnBook();
        System.out.println("Book returned successfully!");
    }

    public List<BorrowRecord> getAllBorrowRecords(){
        return Collections.unmodifiableList(borrowRecords);
    }

    public void restoreBorrowRecords(List<BorrowRecord> records){
        borrowRecords.addAll(records);

        for(BorrowRecord record : records){
            nextRecordId = Math.max(nextRecordId, record.getId() + 1);
        }
    }

}
