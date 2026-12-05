package com.example;

/**
 * Hello world!
 *
 */

import java.util.ArrayList;
import java.util.Scanner;

import com.example.file.fileManager;
import com.example.library.Book;
import com.example.library.BooksManager;
import com.example.records.BorrowedBook;
import com.example.records.BorrowedBookManager;
import com.example.ui.UserInterface;

public class App 
{
    public static void main( String[] args )
    {
      Scanner scan = new Scanner(System.in);
      
      ArrayList<Book> book = new ArrayList<>();
      ArrayList<BorrowedBook> borrowedBook = new ArrayList<>();

      fileManager file = new fileManager(book, borrowedBook); 

      BooksManager bookManager = new BooksManager(book, file);
      BorrowedBookManager borrowedBookManager = new BorrowedBookManager(book, borrowedBook, file);

      UserInterface user = new UserInterface(scan, bookManager, borrowedBookManager);

      user.start();
    }
}
