package com.instance;

class Book {

    String title;
    int pages;

    void readPurpose(String purpose) {
        System.out.println("Title: " + title);
        System.out.println("Pages: " + pages);
        System.out.println(purpose);
    }
}

public class UseBook {

    public static void main(String[] args) {

        Book b = new Book();
        b.title = "Java Basics";
        b.pages = 300;

        b.readPurpose("For learning Java");
    }
}
