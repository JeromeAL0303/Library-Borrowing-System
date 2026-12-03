package com.example.library;

import java.util.ArrayList;

public class BooksManager {
    private ArrayList<Book> book;

    public BooksManager(ArrayList<Book> book) {
        this.book = book;
    }

    public String bookStatus(boolean ifBorrowed) {
        if(ifBorrowed) {
            return "Borrowed";
        } else {
            return "Available";
        }
    }

    public void viewAllBook() {
        for(Book bookInfo : this.book) {
            System.out.println(bookInfo);
        }
    }

    public void addBook(String title, String author) {
        int bookId = 100;

        if(! this.book.isEmpty()) {
            bookId = this.book.get(this.book.size() - 1).getBookId() + 1;
        } else  {
            bookId++;
        }

        this.book.add(new Book(bookId, title, author, this.bookStatus(true)));
    }

    public void removeBook(String title, String author) {
        int bookId = 100;
        
        for(Book book : this.book) {
            if(book.getTitle().equals(title) && book.getAuthor().equals(author)) {
                this.book.remove(book);
                break;
            }
        }

        //Reduce the number of Book ID
        for(Book book : this.book) {
            book.setBookId(bookId++);
        }
    }

    public void searchBook(String[] finder) {
        String[] search = finder;

        if(! (search[0] == null && search[1] == null)) {

            //Book ID
            for(Book book : this.book) {
                if (Integer.valueOf(search[0]) == 1 && Integer.valueOf(search[1]) == book.getBookId()) {
                    System.out.println(book);
                } else if(Integer.valueOf(search[0]) == 2 && book.getTitle().contains(search[1])) {
                    System.out.println(book);
                } else if(Integer.valueOf(search[0]) == 3 && book.getAuthor().contains(search[1])) {
                    System.out.println(book);
                }
            }
        }
    }
}
