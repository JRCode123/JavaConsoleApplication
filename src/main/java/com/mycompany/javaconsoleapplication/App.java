/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.javaconsoleapplication;


public class App {
    public static void main(String[] args) {
        Book b1 = new Book(1, "Java Basics", "Alice Smith", 2021);
        Book b2 = new Book(2, "Inheritance in Java", "Bob Johnson", 2022);
        Book b3 = new Book(3, "Data Structures", "Charlie Brown", 2020);

        Book[] books = {b1, b2, b3};
        Library library = new Library(books, 2, 3);

        System.out.println("Before Sorting:");
        library.displayBooks();

        library.sortBooksByTitle();
        System.out.println("\nAfter Sorting:");
        library.displayBooks();

        // Borrow & return books
        library.borrowBook(2);
        library.displayBooks();

        library.returnBook(2);
        library.displayBooks();
    }
}
