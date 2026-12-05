package com.example.records;

import java.time.LocalDate;
import java.util.ArrayList;

import com.example.file.fileManager;
import com.example.library.Book;
import com.example.library.BooksManager;

public class BorrowedBookManager extends BooksManager {
    private ArrayList<Book> book;
    private ArrayList<BorrowedBook> borrowedBook;
    private fileManager file;
    private LocalDate currentDate;

    public BorrowedBookManager(ArrayList<Book> book, ArrayList<BorrowedBook> borrowed, fileManager file) {
        super(book, file);
        this.book = book;
        this.file = file;
        this.borrowedBook = borrowed;
        this.currentDate = LocalDate.now();
    }
    
    public void addBorrowedBooks(int bookId, String personName) {
       int recordId = 0;

       if(! this.borrowedBook.isEmpty()) {
            recordId = this.borrowedBook.get(this.borrowedBook.size() - 1).getRecordId() + 1;
       } else {
            recordId++;
       }

       for(Book borrowed : this.book) {
            if (borrowed.getBookId() == bookId) {
                borrowed.setStatus(this.bookStatus(true));
                this.borrowedBook.add(new BorrowedBook(recordId, borrowed.getBookId(), borrowed.getTitle(), personName, String.valueOf(this.currentDate), "          ", borrowed.getStatus()));
                System.out.println("Book successfully borrowed!\n");
                System.out.println("Borrow Date: " + this.borrowedBook.get(this.borrowedBook.size() - 1).getBorrowedDate());
                break;
            }
       }                
    }

    public boolean borrowedBookInformation(int bookId) {
        int start = 0;
        int end = this.borrowedBook.size() - 1;

        //Binary Search
        while(start <= end) {

            int middle = (start + end) / 2;

            //Borrowed Book Information
            if(this.borrowedBook.get(middle).getBookId() == bookId) {
                System.out.println("Title      : " + this.borrowedBook.get(middle).getBookTitle());
                System.out.println("Borrower   : " + this.borrowedBook.get(middle).getBorrowedName());
                System.out.println("Borrow Date:" + this.borrowedBook.get(middle).getBorrowedDate());
                System.out.println("Status     : " + this.borrowedBook.get(middle).getStatus());
                return true;
            }

            if(bookId > this.borrowedBook.get(middle).getBookId()) {
                start = middle + 1;
            } else {
                end = middle - 1;
            }
        }
        return false;
    }

    public void returnBorrowedBooks(int bookId) {
        int start = 0;
        int end = this.borrowedBook.size() - 1;

        //Binary Search
        while(start <= end) {
            
            int middle = (start + end) / 2;

            //Return Books
            if(this.borrowedBook.get(middle).getBookId() == bookId) {
                this.borrowedBook.get(middle).setReturnDate(String.valueOf(this.currentDate));
                this.borrowedBook.get(middle).setStatus(this.bookStatus(false));

                //Book Information
                start = 0;
                end = this.book.size() - 1;

                while(start <= end) {
                    int middleBookInfo = (start + end) / 2;

                    if(this.book.get(middleBookInfo).getBookId() == bookId) {
                        this.book.get(middleBookInfo).setStatus(this.bookStatus(false));
                        break;
                    }

                    if(bookId > this.book.get(middleBookInfo).getBookId()) {
                        start = middleBookInfo + 1;
                    } else {
                        end = middleBookInfo - 1;
                    }
                }
                System.out.println("Book successfully returned!\n");
                System.out.println("Return Date: " + this.borrowedBook.get(middle).getReturnDate());
                break;
            }

            if(bookId > this.borrowedBook.get(middle).getBookId()) {
                start = middle + 1;
            } else {
                end = middle - 1;
            }
        }
    }

    public void viewAllBorrowedBooks() {
        String column = " | ";
        for(String columnName : this.file.getBookBorrowedColumnName()) {
            column = column + columnName + " | ";
        }
        
        System.out.println(column);
        for(BorrowedBook book : this.borrowedBook) {
            System.out.println(book);
        }
    }

    public void viewAllActiveBorrowings() {
        int activeBorrowNumber = 0;
        System.out.println("ACTIVE BORROWINGS");
        System.out.println("----------------------------------------\n");
        for(BorrowedBook book : this.borrowedBook) {
            if(book.getStatus().equals(this.bookStatus(true))) {
                activeBorrowNumber++;
                System.out.println("Book ID: " + book.getBookId());
                System.out.println("Title: " + book.getBookTitle());
                System.out.println("Borrower: " + book.getBorrowedName());
                System.out.println("Borrow Date: " + book.getBorrowedDate() + "\n");
                System.out.println("Status: " + book.getStatus());
            }
        }
        System.out.println("Total Active Borrowings: " + activeBorrowNumber);
    }

    public void viewAllReturnedBooks() {
        int returnedNumberBooks = 0;
        System.out.println("RETURNED BOOKS");
        System.out.println("----------------------------------------\n");
        for(BorrowedBook book : this.borrowedBook) {
            if(book.getStatus().equals(this.bookStatus(false))) {
                returnedNumberBooks++;
                System.out.println("Book ID: " + book.getBookId());
                System.out.println("Title: " + book.getBookTitle());
                System.out.println("Borrower: " + book.getBorrowedName());
                System.out.println("Borrow Date: " + book.getBorrowedDate());
                System.out.println("Return Date: " + book.getReturnDate());
                System.out.println("Status: " + book.getStatus());
            }
        }
        System.out.println("Total Returned Books: " + returnedNumberBooks);
    }
}
