package com.example.file;



import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Scanner;

import com.example.library.Book;
import com.example.records.BorrowedBook;


public class fileManager {
    private Path folder;
    private Path bookFile;
    private Path bookBorrowedFile;

    private ArrayList<Book> books;
    private ArrayList<BorrowedBook> borrowedBooks;

    private ArrayList<String> columnBooks;
    private ArrayList<String> columnBorrowedBooks;
    
    public fileManager(ArrayList<Book> book, ArrayList<BorrowedBook> borrowedBook) {
        this.books = book;
        this.borrowedBooks = borrowedBook;

        this.columnBooks = new ArrayList<>();
        this.columnBorrowedBooks = new ArrayList<>();

        this.createBookFile();
        this.createBookBorrowedFile();

        this.readingBooks();
        this.readingBorrowedBooks();
    }

    public void createFolder() throws IOException {
        this.folder = Path.of("data");
        Files.createDirectories(this.folder);
    }

    public void createBookFile() {
        
        try {
            this.createFolder();
            this.bookFile = this.folder.resolve("books.csv");

            if(! Files.exists(this.bookFile)) {
                Files.writeString(this.bookFile, "bookId,title,author,status", StandardOpenOption.CREATE);
            }

            try(Scanner file = new Scanner(this.bookFile)) {
                String column = file.nextLine();
                String[] columnsName = column.split(",");

                for(String name : columnsName) {
                    this.columnBooks.add(name);
                }
            }

        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public void createBookBorrowedFile() {
        try {
            this.createFolder();
            this.bookBorrowedFile = this.folder.resolve("borrowedBook.csv");

            if(! Files.exists(this.bookBorrowedFile)) {
                Files.writeString(this.bookBorrowedFile, "recordId,bookId,title,borrowedName,borrowedDate,returnDate,status", StandardOpenOption.CREATE);
            }

            try(Scanner file = new Scanner(this.bookBorrowedFile)) {
                String column = file.nextLine();

                String[] columnsName = column.split(",");

                for(String name : columnsName) {
                    this.columnBorrowedBooks.add(name);
                }
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public void readingBooks() {

        try(Scanner file = new Scanner(this.bookFile)) {
            this.books.clear();
            file.nextLine();

            while(file.hasNextLine()) {
                String[] book = file.nextLine().split(",");
                
                this.books.add(new Book(Integer.valueOf(book[0]),book[1],book[2],book[3]));
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public void readingBorrowedBooks() {

        try(Scanner file = new Scanner(this.bookBorrowedFile)) {
            this.borrowedBooks.clear();
            file.nextLine();

            while(file.hasNextLine()) {
                String[] borrowedBook = file.nextLine().split(",");

                this.borrowedBooks.add(new BorrowedBook(Integer.valueOf(borrowedBook[0]), Integer.valueOf(borrowedBook[1]),borrowedBook[2], borrowedBook[3], borrowedBook[4], borrowedBook[5], borrowedBook[6]));
            }

        } catch (IOException e) {
            System.out.println(e);
        }
 
    }

    public void updateBooksCsv() {
        try {
            Files.writeString(this.bookFile, "bookId,title,author,status");

            for(Book book : this.books) {
                Files.writeString(this.bookFile,"\n" + book.getBookId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.getStatus(), StandardOpenOption.APPEND);
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public void updateBorrowedBooksCsv() {

        try {
            Files.writeString(this.bookBorrowedFile, "recordId,bookId,title,borrowedName,borrowedDate,returnDate,status");
    
            for(BorrowedBook borrow : this.borrowedBooks) {
                Files.writeString(this.bookBorrowedFile, "\n" + borrow.getRecordId() + "," + borrow.getBookId() + "," + borrow.getBookTitle() + "," + borrow.getBorrowedName() + "," + borrow.getBorrowedDate() + "," + borrow.getReturnDate() + "," + borrow.getStatus(), StandardOpenOption.APPEND);
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public ArrayList<String> getBookColumnName() {
        return this.columnBooks;
    }

    public ArrayList<String> getBookBorrowedColumnName() {
        return this.columnBorrowedBooks;
    }
}
