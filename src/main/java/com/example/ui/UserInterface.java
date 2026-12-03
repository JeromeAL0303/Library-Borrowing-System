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

    public void bookManagement() {
        main:
        while (true) { 
            System.out.println("========================================");
            System.out.println("           BOOK MANAGEMENT");
            System.out.println("========================================\n");

            System.out.println("[1] View All Books");
            System.out.println("[2] Add New Book");
            System.out.println("[3] Remove Book");
            System.out.println("[4] Back to Main Menu\n");

            System.out.println("----------------------------------------");
            System.out.print("Enter choice: ");
            int command = Integer.valueOf(this.scan.nextLine());

            switch(command) {
                case 1: {

                }
            }
        }
    }

    public void borrowedBooks() {

    }

    public void searchBooks() {
  
        main:
        while(true) {
            String[] commandBookManagerSearch = new String[2];
            
            System.out.println("========================================");
            System.out.println("             SEARCH BOOKS");
            System.out.println("========================================\n");

            System.out.println("Search by:");
            System.out.println("[1] Book ID");
            System.out.println("[2] Book Title");
            System.out.println("[3] Author");
            System.out.println("[4] Back to Main Menu\n");

            System.out.print("Enter choice: ");
            int command = Integer.valueOf(this.scan.nextLine());

            

            switch(command) {
                case 1: {
                    System.out.print("Enter book ID: ");
                    int bookId = Integer.valueOf(this.scan.nextLine());
                    commandBookManagerSearch = ("bookId " + bookId).split(" ");
                    break;
                }
                    
                case 2: {
                    System.out.print("Enter book title: ");
                    String title = this.scan.nextLine();
                    commandBookManagerSearch = ("title " + title).split(" ", 2);
                    break;
                }
                    
                case 3: {
                    System.out.print("Enter book author: ");
                    String author = this.scan.nextLine();
                    commandBookManagerSearch = ("author " + author).split(" ", 2);
                    break;
                }
                    
                case 4: {
                    break main;
                }
            }
            this.booksManager.searchBook(commandBookManagerSearch);
        }
    }
}
