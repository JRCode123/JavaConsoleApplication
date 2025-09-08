/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaconsoleapplication;


// Subclass extends Item (Inheritance)
public class Book extends Item {
    private String author;
    private int year;
    private boolean borrowed;

    public Book(int id, String title, String author, int year) {
        super(id, title);
        this.author = author;
        this.year = year;
        this.borrowed = false;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrowBook() {
        borrowed = true;
    }

    public void returnBook() {
        borrowed = false;
    }
}
