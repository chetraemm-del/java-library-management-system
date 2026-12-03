
package com.library.repository;

import com.library.model.Book;
import com.library.model.BorrowRecord;
import com.library.model.Member;
import com.library.service.LibraryService;

public class BorrowRecordMapper {

    public BorrowRecordDTO toDTO(BorrowRecord record) {
        return new BorrowRecordDTO(
                record.getId(),
                record.getBook().getId(),
                record.getBorrowedBy().getId(),
                record.getBorrowedAt(),
                record.getReturnedAt()
        );
    }

    public BorrowRecord toEntity(
            BorrowRecordDTO dto,
            LibraryService libraryService
    ) {
        Book book = libraryService.findBookById(dto.getBookId());
        Member member = libraryService.findMemberById(dto.getMemberId());

        if (book == null || member == null) {
            throw new IllegalStateException(
                    "Cannot restore BorrowRecord: Book or Member not found."
            );
        }

        return new BorrowRecord(
                dto.getId(),
                book,
                member,
                dto.getBorrowedAt(),
                dto.getReturnedAt()
        );
    }
}
