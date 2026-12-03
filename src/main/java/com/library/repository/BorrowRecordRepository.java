package com.library.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.library.model.BorrowRecord;
import com.library.service.LibraryService;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BorrowRecordRepository {
    private final ObjectMapper mapper =
            new ObjectMapper().findAndRegisterModules();
    private final BorrowRecordMapper borrowRecordMapper = new BorrowRecordMapper();
    private final File file = new File("borrowRecords.json");

    public void saveBorrowRecords(List<BorrowRecord> records) throws IOException{
        List<BorrowRecordDTO> borrowRecordDTOS = new ArrayList<>();
        for (BorrowRecord record : records){
            BorrowRecordDTO dto = borrowRecordMapper.toDTO(record);
            borrowRecordDTOS.add(dto);
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, borrowRecordDTOS);
    }
    public List<BorrowRecord> loadBorrowRecords(LibraryService libraryService) throws IOException{
        if(!file.exists()){
            return new ArrayList<>();
        }
        List<BorrowRecordDTO> borrowRecordDTOS = mapper.readValue(file, new TypeReference<List<BorrowRecordDTO>>() {
        });
        List<BorrowRecord> records = new ArrayList<>();
        for(BorrowRecordDTO dto : borrowRecordDTOS ){
            BorrowRecord record = borrowRecordMapper.toEntity(dto, libraryService);
            records.add(record);
        }
        return records;
    }
}
