package com.example.records;

import java.time.LocalDate;
import java.util.ArrayList;

import com.example.library.Book;
import com.example.library.BooksManager;

public class BorrowedBookManager extends BooksManager {
    private ArrayList<Book> book;
    private ArrayList<BorrowedBook> borrowedBook;

    private LocalDate currentDate;

    public BorrowedBookManager(ArrayList<Book> book, ArrayList<BorrowedBook> borrowed) {
        super(book);
        this.book = book;
        this.borrowedBook = borrowed;

        this.currentDate = LocalDate.now();
    }
    
    public void borrowedBooks(int bookId, String personName) {
       int recordId = 0;

       if(! this.borrowedBook.isEmpty()) {
            recordId = this.borrowedBook.get(this.borrowedBook.size() - 1).getRecordId() + 1;
       } else {
            recordId++;
       }

       for(Book borrowed : this.book) {
            if (borrowed.getBookId() == bookId) {
                this.borrowedBook.add(new BorrowedBook(recordId, borrowed.getBookId(), personName, String.valueOf(this.currentDate), "          ", this.bookStatus(true)));
                break;
            }
       }



    }
}
