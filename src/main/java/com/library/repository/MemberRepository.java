
package com.library.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.library.model.Book;
import com.library.model.Member;
import com.library.service.LibraryService;

import java.util.ArrayList;


import java.io.File;
import java.io.IOException;
import java.util.List;

public class MemberRepository {

    private final ObjectMapper mapper = new ObjectMapper();
    private final MemberMapper memberMapper = new MemberMapper();


    private final File file = new File("members.json");

    // Save MemberDTO List to JSON
    public void saveMembers(List<Member> members) throws IOException {
       List<MemberDTO> memberDTOS = new ArrayList<>();
       for(Member member : members){
           MemberDTO dto = memberMapper.toDTO(member);
           memberDTOS.add(dto);
       }
       mapper.writerWithDefaultPrettyPrinter().writeValue(file, memberDTOS);
    }

    // Load MemberDTO List from JSON
    public List<Member> loadMembers(LibraryService libraryService) throws IOException {

        if (!file.exists()) {
            return new ArrayList<>();
        }

        List<MemberDTO> memberDTOS = mapper.readValue(
                file,
                new TypeReference<List<MemberDTO>>() {}
        );

        List<Member> members = new ArrayList<>();

        for (MemberDTO dto : memberDTOS) {
            Member member = memberMapper.toEntity(dto, libraryService);
            members.add(member);
        }

        return members;
    }

}
