package com.library.repository;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MemberDTO {
    private int id;
    private String name;
    private String email;
    private List<Integer> borrowedBookIds;

    @JsonCreator
    public MemberDTO(
            @JsonProperty("id") int id,
            @JsonProperty("name") String name,
            @JsonProperty("email") String email,
            @JsonProperty("borrowedBookIds") List<Integer> borrowedBookIds
    ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.borrowedBookIds = new ArrayList<>(borrowedBookIds);
    }

    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public String getEmail(){
        return email;
    }
    public List<Integer> getBorrowedBookIds(){
        return Collections.unmodifiableList(borrowedBookIds);
    }
    public static void main() {
        List<Integer> ids = new ArrayList<>();
        ids.add(101);
        ids.add(102);

        MemberDTO memberDTO = new MemberDTO(1, "Chhuy", "chhuy@gmail.com", ids);

        System.out.println(memberDTO.getBorrowedBookIds());
    }
}
