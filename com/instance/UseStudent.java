package com.instance;

class Student {

    String name;
    int marks;

    void result() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class UseStudent {

    public static void main(String[] args) {

        Student s = new Student();
        s.name = "Divya";
        s.marks = 85;

        s.result();
    }
}
