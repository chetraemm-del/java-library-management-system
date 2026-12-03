package com.library.service;


import com.library.model.Book;
import com.library.model.Member;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryService {

    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    public boolean addBook(Book book){
        if(book == null){
            System.out.println("Invalid book!");
            return false;
        }

        if(books.contains(book)){
            System.out.println("Book ID already exists!");
            return false;
        }

        books.add(book);
        return true;

    }

    public void removeBook(int bookId){
        Book foundBook = null;
        for(Book book : books){
            if(book.getId() == bookId){
                foundBook = book;
                break;
            }
        }
        if(foundBook == null){
            System.out.println("Book not found!");
        }else{
            books.remove(foundBook);
            System.out.println("Book removed successfully!");
        }

    }
    public List<Book> getAllBooks(){
        return Collections.unmodifiableList(books);
    }

    public Book findBookById(int bookId){
        for(Book book : books){
            if(book.getId() == bookId){
                return book;
            }
        }
        System.out.println("Book not found!");
        return null;
    }

    public List<Book> searchBooks(String keyword){
        List<Book> foundBooks = new ArrayList<>();

        if(keyword == null || keyword.trim().isEmpty()){
            return foundBooks;
        }

        String lowerCaseKeyword = keyword.toLowerCase();

        for(Book book : books){
            if(book.getTitle().toLowerCase().contains(lowerCaseKeyword)){
                foundBooks.add(book);
            }

        }
        return foundBooks;
    }

    public List<Book> getAvailableBooks(){
        List<Book> availableBooks = new ArrayList<>();
        for(Book book : books){
            if(book.isAvailable()){
                availableBooks.add(book);
            }
        }
        return availableBooks;
    }

    public boolean addMember(Member member){
        if(member == null){
            System.out.println("Invalid member!");
            return false;
        }
        for(Member existingMember : members){
            if(existingMember.getId() == member.getId()){
                System.out.println("Member ID already exists!");
                return false;
            }
        }
        members.add(member);
        return true;

    }
    public List<Member> getAllMembers(){
        return Collections.unmodifiableList(members);
    }
    public Member findMemberById(int memberId){
        for(Member member : members){
            if(member.getId() == memberId){
                return member;
            }
        }
        System.out.println("Member not found!");
        return null;
    }
    public void removeMember(int memberId){
        Member foundMember = null;
        for(Member member : members){
            if(member.getId() == memberId){
                foundMember = member;
                break;
            }
        }
        if(foundMember == null){
            System.out.println("Member not found!");
        }else{
            members.remove(foundMember);
            System.out.println("Member removed successfully!");
        }

    }
}
