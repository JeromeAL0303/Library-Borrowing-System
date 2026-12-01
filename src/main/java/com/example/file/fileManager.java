package com.example.file;

import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.io.IOException;
import java.util.ArrayList;

import com.example.library.Book;
import com.example.records.BorrowedBook;


public class fileManager {
    private Path folder;
    private Path bookFile;
    private Path bookBorrowedFile;

    private ArrayList<Book> book;
    private ArrayList<BorrowedBook> borrowedBook;
    
    public fileManager(ArrayList<Book> book, ArrayList<BorrowedBook> borrowedBook) {
        this.book = book;
        this.borrowedBook = borrowedBook;

        this.createFolder();
        this.createBookFile();
        this.createBookBorrowedFile();
    }

    public void createFolder() {
        this.folder = Path.of("data");
        Files.createDictories(folder);
    }

    public void createBookFile() {
        this.bookFile = this.folder.resolve("books.csv");

        if(! this.file.exist()) {
            Files.writeString(this.file, "bookId,title,author,status");
        }
    }

    public void createBookBorrowedFile() {
        this.bookBorrowedFile = this.folder.resolve("borrowedBook.csv");

        if(! this.bookBorrowedFile) {
            Files.writeString(this.bookBorrowedFile, "recordId,bookId,borrowedName,borrowedDate,returnDate,status");
        }
    }

    public void readingBooks() {

        book.clear();
        file.nextLine();

        while(file.hasNextLine()) {
            String[] book = file.nextLine().split(",");

            
        }
    }
}
