package com.library.repository;

import com.library.model.Book;
import com.library.model.Member;
import com.library.service.LibraryService;

import java.util.ArrayList;
import java.util.List;

public class MemberMapper {
    public MemberDTO toDTO(Member member){
        List<Integer> bookId = new ArrayList<>();

        for(Book book : member.getBooksBorrowed()){
            bookId.add(book.getId());
        }
        return new MemberDTO(
                member.getId(),
                member.getName(),
                member.getEmail(),
                bookId
        );

    }

    public Member toEntity(MemberDTO dto, LibraryService libraryService){
        Member member = new Member(
                dto.getId(),
                dto.getName(),
                dto.getEmail()
        );

        for(Integer bookId : dto.getBorrowedBookIds()){
            Book book = libraryService.findBookById(bookId);
            if (book != null) {
                member.restoreBorrowedBook(book);
            }
        }
        return member;
    }
}
