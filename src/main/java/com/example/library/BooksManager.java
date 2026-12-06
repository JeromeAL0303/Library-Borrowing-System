package com.example.library;

import java.util.ArrayList;

import com.example.file.fileManager;

public class BooksManager {
    private fileManager file;

    private ArrayList<Book> book;

    public BooksManager(ArrayList<Book> book, fileManager file) {
        this.book = book;
        this.file = file;
    }

    public void savingFile() {
        this.file.updateBooksCsv();
        this.file.updateBorrowedBooksCsv();
    }

    public String bookStatus(boolean ifBorrowed) {
        if(ifBorrowed) {
            return "Borrowed";
        } else {
            return "Available";
        }
    }

    public void viewAllBook() {
        String column = " | ";
        for(String columnName : this.file.getBookColumnName()) {
            column = column + columnName + " | ";
        }

        System.out.println(column);
        for(Book bookInfo : this.book) {
            System.out.println(bookInfo);
        }
    }

    public boolean addBook(String title, String author) {
        int bookId = 100;

        if(! this.book.isEmpty()) {
            bookId = this.book.get(this.book.size() - 1).getBookId() + 1;
        } else  {
            bookId++;
        }

        for(Book book : this.book) {
            if(book.getTitle().equals(title)) {
                return false;              
            }
        }
       
        this.book.add(new Book(bookId, title, author, this.bookStatus(false)));
   
        System.out.println("Book successfully added!\n");
        System.out.println("Generated Book ID: " + bookId);
        return true;
    }

    public boolean removeBook(String title, String author) {
        int bookId = 101;
        
        for(Book book : this.book) {
            if(book.getTitle().equals(title) && book.getAuthor().equals(author)) {
                this.book.remove(book);

                //Reset the number of Book ID
                for(Book book2 : this.book) {
                    book2.setBookId(bookId++);
                }
       
                return true;
            }
        }
        return false;
    }

    public void searchBook(String[] finder) {
        String[] search = finder;
        
        String column = "\n";

        for (String name : this.file.getBookColumnName()) {
            column = column +  name + " | ";
        }

        System.out.println(column);
        
        if(! (search[0] == null && search[1] == null)) {

            //Book ID
            for(Book book : this.book) {
                if (search[0].equals("bookId") && Integer.valueOf(search[1]) == book.getBookId()) {
                    System.out.println(book);
                } else if(search[0].equals("title") && book.getTitle().contains(search[1])) {
                    System.out.println(book);
                } else if(search[0].equals("author") && book.getAuthor().contains(search[1])) {
                    System.out.println(book);
                }
            }
        } else {
            System.out.println("No Records.");
        }
    }

    public boolean bookInformation(int bookId) {
        int start = 0;
        int end = this.book.size() - 1;

        while(start <= end) {

            int middle = (start + end) / 2;

            if (this.book.get(middle).getBookId() == bookId) {
                if(this.book.get(middle).getStatus().equals(this.bookStatus(true))) {
                    System.out.println("Status: " + this.book.get(middle).getStatus() + "\n");
                    System.out.println("This book is currently unavailable.");
                    return false;
                } else {
                    System.out.println("Book Information");
                    System.out.println("----------------------------------------");
                    System.out.println("Title   : " + this.book.get(middle).getTitle());
                    System.out.println("Author  : " + this.book.get(middle).getAuthor());
                    System.out.println("Status  : " + this.book.get(middle).getStatus());
                    System.out.println("----------------------------------------\n");
                }
                
                return true;
            }

            if(bookId > this.book.get(middle).getBookId()) {
                start = middle + 1;
            } else {
                end = middle - 1;
            }
        }
        System.out.println("\nBook not found.");
        return false;
    }
}
