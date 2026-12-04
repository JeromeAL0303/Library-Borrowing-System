package com.example.records;

public class BorrowedBook {
    private int recordId;
    private int bookId;
    private String bookTitle;
    private String borrowedName;
    private String borrowedDate;
    private String returnDate;
    private String status;

    public BorrowedBook(int recordId, int bookId, String title, String borrowedName, String borrowedDate, String returnDate, String status) {
        this.recordId = recordId;
        this.bookId = bookId;
        this.bookTitle = title;
        this.borrowedName = borrowedName;
        this.borrowedDate = borrowedDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public int getRecordId() {
        return this.recordId;
    }

    public int getBookId() {
        return this.bookId;
    }

    public String getBookTitle() {
        return this.bookTitle;
    }

    public String getBorrowedName() {
        return this.borrowedName;
    }

    public String getBorrowedDate() {
        return this.borrowedDate;
    }

    public String getReturnDate() {
        return this.returnDate;
    }

    public String getStatus() {
        return this.status;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setBorrowedName(String borrowedName) {
        this.borrowedName = borrowedName;
    }

    public void setBorrowedDate(String borrowedDate) {
        this.borrowedDate = borrowedDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return this.recordId + " | " + this.bookId + " | " + this.borrowedName + " | " + this.borrowedDate + " | " + this.returnDate + " | " + this.status;
    }
}
