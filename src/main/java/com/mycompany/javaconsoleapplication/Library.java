/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaconsoleapplication;


import java.util.ArrayList;

public class Library {
    private Book[] books;  // 1D array
    private String[][] shelves; // 2D array (rows = shelves, cols = slots)
    private ArrayList<Book> borrowedBooks; // ArrayList

    public Library(Book[] books, int rows, int cols) {
        this.books = books;
        this.shelves = new String[rows][cols];
        this.borrowedBooks = new ArrayList<>();
    }

    // Bubble sort by title
    public void sortBooksByTitle() {
        for (int i = 0; i < books.length - 1; i++) {
            for (int j = 0; j < books.length - 1 - i; j++) {
                if (books[j].getTitle().compareTo(books[j + 1].getTitle()) > 0) {
                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }
    }

    public void borrowBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId && !b.isBorrowed()) {
                b.borrowBook();
                borrowedBooks.add(b);
                System.out.println("Borrowed: " + b.getTitle());
                return;
            }
        }
        System.out.println("Book not available.");
    }

    public void returnBook(int bookId) {
        for (Book b : borrowedBooks) {
            if (b.getId() == bookId) {
                b.returnBook();
                borrowedBooks.remove(b);
                System.out.println("Returned: " + b.getTitle());
                return;
            }
        }
        System.out.println("Book not found in borrowed list.");
    }

    public void displayBooks() {
        System.out.println("\n===== Library Books =====");
        for (Book b : books) {
            System.out.println(b.getId() + " | " + b.getTitle() + " | " +
                               b.getAuthor() + " (" + b.getYear() + ") | " +
                               (b.isBorrowed() ? "Borrowed" : "Available"));
        }
    }

    public Book[] getBooks() {
        return books;
    }
}

