package com.example.ui;

import java.util.Scanner;

import com.example.library.BooksManager;
import com.example.records.BorrowedBookManager;

public class UserInterface {
    private BooksManager booksManager;
    private BorrowedBookManager borrowedBooks;
    private Scanner scan;

    public UserInterface(Scanner scanner, BooksManager bookManager, BorrowedBookManager borrowedBook) {
        this.booksManager = bookManager;
        this.borrowedBooks = borrowedBook;
        this.scan = scanner;
    }

    public void start() {

    }

    public void borrowedBooks() {

    }
}
