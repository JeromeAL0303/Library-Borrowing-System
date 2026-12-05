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
        main:
        while (true) { 
            System.out.println("========================================");
            System.out.println("       LIBRARY BORROWING SYSTEM");
            System.out.println("========================================\n");

            System.out.println("[1] Book Management");
            System.out.println("[2] Borrow a Book");
            System.out.println("[3] Return a Book");
            System.out.println("[4] Borrowing Records");
            System.out.println("[5] Search Books");
            System.out.println("[6] Exit\n");

            System.out.println("----------------------------------------");
            System.out.print("Enter choice: ");
            int command = Integer.valueOf(this.scan.nextLine());

            switch(command) {
                case 1: {
                    this.bookManagement();
                    break;
                }
                case 2: {
                    this.borrowedBooks();
                    break;
                }
                case 3: {
                    this.returnBorrowedBooks();
                    break;
                }
                case 4: {
                    this.borrowingRecords();
                    break;
                }
                case 5: {
                    this.searchBooks();
                    break;
                }
                case 6: {
                    if(this.savingRecords()) {
                        break main;
                    }
                    break;
                }
                default: {
                    System.out.println("Invalid Input.");
                }
            }
        }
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
                    this.booksManager.viewAllBook();
                    break;
                }
                case 2: {
                    System.out.println("========================================");
                    System.out.println("             ADD NEW BOOK");
                    System.out.println("========================================\n");

                    System.out.print("Book Title: ");
                    String title = this.scan.nextLine();

                    System.out.print("Author: ");
                    String author = this.scan.nextLine();

                    
                    if (! this.booksManager.addBook(title, author)) {
                        System.out.println("Book not added.");
                    }

                    break;
                }
                case 3: {
                    System.out.println("========================================");
                    System.out.println("             REMOVE BOOK");
                    System.out.println("========================================\n");

                    System.out.print("Book Title: ");
                    String title = this.scan.nextLine();

                    System.out.print("Author: ");
                    String author = this.scan.nextLine();

                    if(this.booksManager.removeBook(title, author)) {
                        System.out.println("Book successfully remove.");
                    }
                    break;
                }
                case 4: {
                    break main;
                }
                default: {
                    System.out.println("Invalid Input.");
                }
            }
        }
    }

    public void borrowedBooks() {
        main:
        while (true) { 
            System.out.println("========================================");
            System.out.println("            BORROW A BOOK");
            System.out.println("========================================\n");

            System.out.print("Enter Book ID: ");
            int bookId = Integer.valueOf(this.scan.nextLine());
            System.out.println("");

            

            if(this.booksManager.bookInformation(bookId)) {
    
                System.out.print("Borrower Name: ");
                String borrowerName = this.scan.nextLine();
                
                confirm:
                while(true) {
                    System.out.print("Confirm borrowing? (Y/N): ");
                    String confirm = this.scan.nextLine().toUpperCase();

                    switch(confirm) {
                        case "Y": {
                            this.borrowedBooks.addBorrowedBooks(bookId, borrowerName);
                            break confirm;
                        }
                        case "N": {
                            System.out.println("Borrowing process stop. Book are not borrowed.");
                            break confirm;
                        }
                        default: {
                            System.out.println("Invalid input.");
                        }

                    }
                }
                break main;
            } 

        }
    }

    public void returnBorrowedBooks() {
        System.out.println("========================================");
        System.out.println("            RETURN A BOOK");
        System.out.println("========================================\n");
        System.out.print("Enter Book ID: ");
        int bookId = Integer.valueOf(this.scan.nextLine());

        System.out.println("Book Information");
        System.out.println("----------------------------------------");
        if (this.borrowedBooks.borrowedBookInformation(bookId)) {
             System.out.println("----------------------------------------\n");

             confirm:
             while (true) { 
                 System.out.print("Confirm return? (Y/N): ");
                 String confirm = this.scan.nextLine().toUpperCase();

                 switch(confirm) {
                    case "Y": {
                        this.borrowedBooks.returnBorrowedBooks(bookId);
                        break confirm;
                    }
                    case "N": {
                        System.out.println("The book has not been returned.");
                        break confirm;
                    }
                    default: {
                        System.out.println("Invalid Input.");
                    }
                 }
             }
        }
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

    public void borrowingRecords() {
        
        main:
        while (true) { 
            System.out.println("========================================");
            System.out.println("         BORROWING RECORDS");
            System.out.println("========================================\n");   
            
            System.out.println("[1] View All Records");
            System.out.println("[2] View Active Borrowings");
            System.out.println("[3] View Returned Books");
            System.out.println("[4] Back to Main Menu\n");

            System.out.println("----------------------------------------\n");
            System.out.print("Enter choice: ");
            int command = Integer.valueOf(this.scan.nextLine());

            switch(command) {
                case 1: {
                    this.borrowedBooks.viewAllBorrowedBooks();
                    break;
                }
                case 2: {
                    this.borrowedBooks.viewAllActiveBorrowings();
                    break;
                }
                case 3: {
                    this.borrowedBooks.viewAllReturnedBooks();
                    break;
                }
                case 4: {
                    break main;
                }
                default: {
                    System.out.println("Invalid Input.");
                }
            }
        }
    }

    public boolean savingRecords() {
        System.out.println("========================================");
        System.out.println("           LIBRARY SYSTEM");
        System.out.println("========================================\n");

        
        
        con:
        while (true) { 
            System.out.print("Are you sure you want to exit? (Y/N): ");
            String confirm = this.scan.nextLine().toUpperCase();
            
            switch(confirm) {
                case "Y": {
                    System.out.println("Saving records...");
                    this.booksManager.savingFile();
                    System.out.println("Data saved successfully.\n");

                    System.out.println("Thank you for using the Library Borrowing System!");
                    System.out.println("Program terminated.");
                    return true;
                }
                case "N": {
                    break con;
                }
                default: {
                    System.out.println("Invalid Input.");
                }
            }
        }
        System.out.println("Not saved.");
        return false;
    }
}
