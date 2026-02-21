package com.instance;

class Laptop {

    String brand;
    int ram;

    void specs() {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ram + "GB");
    }
}

public class UseLaptop {

    public static void main(String[] args) {

        Laptop l = new Laptop();
        l.brand = "HP";
        l.ram = 8;

        l.specs();
    }
}
