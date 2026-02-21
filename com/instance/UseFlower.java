package com.instance;



class Flower{

	String color;

	int petals;

	void purpose(String reason) {

		System.out.println("Color:"+color);

		System.out.println("petals:"+petals);

		System.out.println(reason);

	}

}

public class UseFlower {

	public static void main(String[] args) {

		Flower flower = new Flower();

		flower.color="pink";

		flower.petals =5;

		flower.purpose("For decoration");

	}

	



}