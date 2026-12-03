package com.library.test;

import com.library.model.Book;
import com.library.model.BorrowRecord;
import com.library.model.Member;
import com.library.repository.BorrowRecordRepository;
import com.library.service.LibraryService;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BorrowRecordRepositoryTest {
    public static void main(String[] args) throws IOException {
        Book book = new Book(1, "Clean Code", "Robert C. Martin");
        Member member = new Member(1, "Chetra", "chetra@gmail.com");
        LibraryService libraryService = new LibraryService();
        libraryService.addBook(book);
        libraryService.addMember(member);

        member.borrowBook(book);

        List<BorrowRecord> records = new ArrayList<>();
        BorrowRecordRepository repository = new BorrowRecordRepository();
        BorrowRecord record = new BorrowRecord(1, book, member);

        records.add(record);



        repository.saveBorrowRecords(records);

        List<BorrowRecord> borrowRecords = repository.loadBorrowRecords(libraryService);

        System.out.println(borrowRecords.get(0).getId());
        System.out.println(borrowRecords.get(0).getBook());
        System.out.println(borrowRecords.get(0).getBorrowedBy());
        System.out.println(borrowRecords.get(0).getBorrowedAt());
        System.out.println(borrowRecords.get(0).getReturnedAt());
    }


}
