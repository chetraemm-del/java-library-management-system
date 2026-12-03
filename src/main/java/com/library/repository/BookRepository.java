package com.library.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.library.model.Book;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    private final ObjectMapper mapper = new ObjectMapper();

    public void saveBooks(List<Book>books) throws IOException{
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File("books.json"), books);
    }
    public List<Book> loadBooks() throws IOException {
        File file = new File("books.json");

        if (!file.exists()) {
            return new ArrayList<>();
        }

        return mapper.readValue(
                file,
                new TypeReference<List<Book>>() {}
        );
    }
}
