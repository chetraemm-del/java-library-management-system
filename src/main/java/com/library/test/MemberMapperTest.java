package com.library.test;

import com.library.model.Book;
import com.library.model.Member;
import com.library.repository.MemberDTO;
import com.library.repository.MemberMapper;
import com.library.service.LibraryService;

public class MemberMapperTest {

    public static void main(String[] args) {

        // Create Book objects
        Book book1 = new Book(101, "Java", "James");
        Book book2 = new Book(102, "C++", "Bjarne");

        // Create Member
        Member member = new Member(
                1,
                "Chetra",
                "chetra@gmail.com"
        );

        // Member borrows books
        member.borrowBook(book1);
        member.borrowBook(book2);

        // Convert Member to MemberDTO
        MemberMapper mapper = new MemberMapper();
        MemberDTO dto = mapper.toDTO(member);

        // Print result
        System.out.println(dto.getId());
        System.out.println(dto.getName());
        System.out.println(dto.getEmail());
        System.out.println(dto.getBorrowedBookIds());

        // Create a new LibraryService
        LibraryService libraryService = new LibraryService();

// Register books in LibraryService
        Book book3 = new Book(101, "Java", "James");
        Book book4 = new Book(102, "C++", "Bjarne");

        libraryService.addBook(book3);
        libraryService.addBook(book4);

// Convert DTO back to Member
        Member restoredMember = mapper.toEntity(dto, libraryService);

// Print result
        System.out.println(restoredMember.getName());
        System.out.println(restoredMember.getBooksBorrowed());
    }
}