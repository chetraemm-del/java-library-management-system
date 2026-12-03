package com.library.test;

import com.library.model.Book;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.service.LibraryService;

import java.util.List;

public class MemberRepositoryTest {

    public static void main(String[] args) throws Exception {

        LibraryService libraryService = new LibraryService();

        BookRepository bookRepository = new BookRepository();

        List<Book> books = bookRepository.loadBooks();

        for (Book book : books) {
            libraryService.addBook(book);
        }
    }
}