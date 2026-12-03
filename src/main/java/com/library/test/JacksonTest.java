
package com.library.test;

import com.library.model.Book;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.service.LibraryService;

import java.util.List;

public class JacksonTest {

    public static void main(String[] args) {
        try {
            BookRepository repository = new BookRepository();

            // Create a new book
            Book book = new Book(999, "Clean Code", "Robert Martin");

            // Borrow the book
            book.borrowBook();

            // Save to JSON
            repository.saveBooks(List.of(book));

            // Load from JSON
            List<Book> books = repository.loadBooks();

            // Check availability
            System.out.println(books.get(0).isAvailable());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
