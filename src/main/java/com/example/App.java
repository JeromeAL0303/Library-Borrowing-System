package com.example;

/**
 * Hello world!
 *
 */

import java.util.ArrayList;
import java.util.Scanner;

import com.example.file.fileManager;
import com.example.library.Book;
import com.example.records.BorrowedBook;

public class App 
{
    public static void main( String[] args )
    {
      Scanner scan = new Scanner(System.in);
      
      ArrayList<Book> book = new ArrayList<>();
      ArrayList<BorrowedBook> borrowedBook = new ArrayList<>();

      fileManager file = new fileManager(book, borrowedBook); 

      
    }
}
