package com.library.app;

import com.library.model.Book;
import com.library.model.BorrowRecord;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.BorrowRecordRepository;
import com.library.repository.MemberRepository;
import com.library.service.BorrowService;
import com.library.service.LibraryService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    private boolean running = true;
    private final LibraryService libraryService;
    private final BorrowService borrowService;
    private final Scanner scanner;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public LibraryApp() {
        this.libraryService = new LibraryService();
        this.borrowService = new BorrowService(libraryService);
        this.scanner = new Scanner(System.in);
        this.bookRepository = new BookRepository();
        this.memberRepository = new MemberRepository();
        this.borrowRecordRepository = new BorrowRecordRepository();
    }

    private void addBook() throws IOException {
        int id = readInt("Enter Book Id: ");
        scanner.nextLine();

        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Book Author: ");
        String author = scanner.nextLine();

        Book book = new Book(id, title, author);
        if (libraryService.addBook(book)) {
            System.out.println("Book added successfully.");
        }

        promptMenuOrExit();
    }

    private void viewAllBooks() throws IOException {
        if (libraryService.getAllBooks().isEmpty()) {
            System.out.println("No books found!");
            promptMenuOrExit();
            return;
        } else {
            printBooks(libraryService.getAllBooks());
        }
        promptMenuOrExit();
    }

    public void searchBook() throws IOException {
        scanner.nextLine();
        System.out.print("Search books: ");
        String keyword = scanner.nextLine();
        List<Book> books = libraryService.searchBooks(keyword);
        if (books.isEmpty()) {
            System.out.println("No books found!");
        } else {
            printBooks(books);
        }
        promptMenuOrExit();
    }

    private void viewAvailableBooks() throws IOException {
        List<Book> availableBooks = libraryService.getAvailableBooks();
        if (availableBooks.isEmpty()) {
            System.out.println("No available books found!");
        } else {
            printBooks(availableBooks);
        }
        promptMenuOrExit();
    }

    private void printBooks(List<Book> books) {
        System.out.println("\n===== BOOK LIST =====");

        for (Book book : books) {
            System.out.println("ID: " + book.getId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("----------------------");
        }
    }

    private void promptMenuOrExit() throws IOException {
        System.out.println("Choose an option.");
        System.out.println("1. Menu");
        System.out.println("2. Exit");
        while (running) {
            int choice = readInt("Option: ");
            switch (choice) {
                case 1:
                    return;
                case 2:
                    saveData();
                    running = false;
                    System.out.println("Good bye");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public void addMember() throws IOException {
        int id = readInt("Enter Id: ");
        scanner.nextLine();
        System.out.print("Enter Member Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Member Email: ");
        String email = scanner.nextLine();

        Member member = new Member(id, name, email);
        if (libraryService.addMember(member)) {
            System.out.println("Member added successfully.");
        }

        promptMenuOrExit();
    }

    public void viewAllMembers() throws IOException {
        List<Member> members = libraryService.getAllMembers();
        System.out.println("========= Members List========");
        if (members.isEmpty()) {
            System.out.println("No members found!");
            promptMenuOrExit();
            return;
        }
        for (Member member : members) {
            System.out.println("Id: " + member.getId());
            System.out.println("Name: " + member.getName());
            System.out.println("Email: " + member.getEmail());
            System.out.println("Book Borrows: ");
            if (member.getBooksBorrowed().isEmpty()) {
                System.out.println("   No books borrowed.");
            } else {
                for (Book book : member.getBooksBorrowed()) {
                    System.out.println("   Id: " + book.getId());
                    System.out.println("   Title: " + book.getTitle());
                }
            }
            System.out.println("-----------------------------");
        }
        promptMenuOrExit();
    }

    private void borrowBook() throws IOException {
        int memberId = readInt("Enter Member Id: ");
        int bookId = readInt("Enter Book Id: ");

        borrowService.borrowBook(memberId, bookId);
        promptMenuOrExit();
    }

    private void returnBook() throws IOException {
        int memberId = readInt("Enter Member Id: ");
        int bookId = readInt("Enter Book Id: ");

        borrowService.returnBook(memberId, bookId);
        promptMenuOrExit();
    }

    private void viewBorrowRecords() throws IOException {
        List<BorrowRecord> records = borrowService.getAllBorrowRecords();
        if (records.isEmpty()) {
            System.out.println("No borrow records found!");
            promptMenuOrExit();
            return;
        }

        System.out.println("\n===== BORROW RECORDS =====");
        for (BorrowRecord record : records) {
            System.out.println("Record ID: " + record.getId());
            System.out.println("Member: " + record.getBorrowedBy().getName() + " (ID: " + record.getBorrowedBy().getId() + ")");
            System.out.println("Book: " + record.getBook().getTitle() + " (ID: " + record.getBook().getId() + ")");
            System.out.println("Borrowed At: " + record.getBorrowedAt());
            System.out.println("Returned At: " + (record.getReturnedAt() == null ? "Not returned yet" : record.getReturnedAt()));
            System.out.println("Status: " + (record.getReturnedAt() == null ? "Borrowed" : "Returned"));
            System.out.println("----------------------");
        }
        promptMenuOrExit();
    }

    public void removeBook() throws IOException {
        int bookId = readInt("Enter Book Id: ");
        for (BorrowRecord record : borrowService.getAllBorrowRecords()) {
            if (record.getBook().getId() == bookId) {
                System.out.println("Cannot remove this book! It has borrowing history.");
                promptMenuOrExit();
                return;
            }
        }
        libraryService.removeBook(bookId);
        saveData();
        promptMenuOrExit();
    }

    public void removeMember() throws IOException {
        int memberId = readInt("Enter Member Id: ");
        for (BorrowRecord record : borrowService.getAllBorrowRecords()) {
            if (record.getBorrowedBy().getId() == memberId) {
                System.out.println("Cannot remove this member! It has borrowing history.");
                promptMenuOrExit();
                return;
            }
        }
        Member member = libraryService.findMemberById(memberId);
        if (member == null) {
            return;
        }
        if (!member.getBooksBorrowed().isEmpty()) {
            System.out.println("Cannot remove member while they still have borrowed books.");
            promptMenuOrExit();
            return;
        }
        libraryService.removeMember(memberId);
        saveData();
        promptMenuOrExit();
    }

    public void start() throws IOException {
        running = true;
        loadData();
        while (running) {
            displayMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 0:
                    saveData();
                    running = false;
                    System.out.println("Good bye");
                    break;
                case 1:
                    addBook();
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    viewAvailableBooks();
                    break;
                case 5:
                    addMember();
                    break;
                case 6:
                    viewAllMembers();
                    break;
                case 7:
                    borrowBook();
                    break;
                case 8:
                    returnBook();
                    break;
                case 9:
                    viewBorrowRecords();
                    break;
                case 10:
                    removeBook();
                    break;
                case 11:
                    removeMember();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);

            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            } else {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
            }
        }
    }

    private void loadData() throws IOException {
        List<Book> books = bookRepository.loadBooks();
        for (Book book : books) {
            libraryService.addBook(book);
        }

        List<Member> members = memberRepository.loadMembers(libraryService);
        for (Member member : members) {
            libraryService.addMember(member);
        }

        List<BorrowRecord> records = borrowRecordRepository.loadBorrowRecords(libraryService);
        borrowService.restoreBorrowRecords(records);
    }

    private void saveData() throws IOException {
        List<Book> books = libraryService.getAllBooks();
        bookRepository.saveBooks(books);

        List<Member> members = libraryService.getAllMembers();
        memberRepository.saveMembers(members);

        List<BorrowRecord> borrowRecords = borrowService.getAllBorrowRecords();
        borrowRecordRepository.saveBorrowRecords(borrowRecords);
    }

    private void displayMenu() {
        System.out.println("\n====== LIBRARY MANAGEMENT SYSTEM ======");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book");
        System.out.println("4. View Available Books");
        System.out.println("5. Add Member");
        System.out.println("6. View All Members");
        System.out.println("7. Borrow Book");
        System.out.println("8. Return Book");
        System.out.println("9. View Borrow Records");
        System.out.println("10. Remove Book");
        System.out.println("11. Remove Member");
        System.out.println("0. Exit");
        System.out.println("=========================================");
    }
}