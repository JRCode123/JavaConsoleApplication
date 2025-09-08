/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.javaconsoleapplication;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    @Test
    public void testBookBorrowReturn() {
        Book b1 = new Book(1, "Java Basics", "Alice Smith", 2021);
        Book[] books = {b1};
        Library library = new Library(books, 1, 1);

        library.borrowBook(1);
        assertTrue(b1.isBorrowed(), "Book should be marked as borrowed");

        library.returnBook(1);
        assertFalse(b1.isBorrowed(), "Book should be marked as available again");
    }
}
