package com.library.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
public class Book {
    private final int id;
    private String title;
    private String author;
    private boolean available = true;


    // For Jackson
    @JsonCreator
    public Book(
            @JsonProperty("id") int id,
            @JsonProperty("title") String title,
            @JsonProperty("author") String author,
            @JsonProperty("available") boolean available
    ) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = available;
    }

    // For creating new Books
    public Book(int id, String title, String author) {
        this(id, title, author, true);
    }
    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public boolean isAvailable(){
        return available;
    }
    public String getAuthor(){
        return author;
    }

    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this.author = author;
    }

    public boolean borrowBook(){
        if(available){
            available = false;
            return true;
        }
        return false;
    }
    public void returnBook(){
        if(available){
            System.out.println("Book already returned!");
        }else{
            available = true;
        }
    }
    @Override
    public String toString(){
        return "Id: " + id + "Title: " + title + "Author: " + author + "Available: " + available;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj == null || getClass() != obj.getClass()){
            return false;
        }

        Book book = (Book) obj;

        return this.id == book.id;
    }

    @Override
    public int hashCode(){
        return Objects.hash(id);
    }

    public static void main(String[] args) {
        Book book = new Book(1, "Clean Code", "Robert Martin");
        Book book1 = new Book(1, "Clean Code", "Robert Martin");
        Book book2 = new Book(1, "Java Basics", "James");

        System.out.println(book1.equals(book2));

        book.borrowBook();
        book.borrowBook();
        book.returnBook();
        book.returnBook();

        
        System.out.println(book);
    }
}
