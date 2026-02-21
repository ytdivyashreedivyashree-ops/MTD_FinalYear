package com.oop.inheritance;
 class Car {
	 String color;
	 int speed;
	 static int wheel=4;
	 
	 public void info() {
		System.out.println("Color of the car is: "+this.color);
		System.out.println("The car runs at the speed of: "+this.speed+"\n");
		System.out.println("The car has: "+wheel+"\n");
	}
 }
 
 class BMW extends Car {

	public BMW(String color, int speed) {
		super.color=color;
		super.speed=speed;
		System.out.println(color);
	}
	 
 }
 class Audi extends Car{

	public Audi(String color, int speed) {
		super.color=color;
		super.speed=speed;
	}
	 
 }
 class Swift extends Car{

	public Swift(String color, int speed) {
		super.color=color;
		super.speed=speed;
	}
	 
 }
 
public class UseCar {

	public static void main(String[] args) {
		BMW b=new BMW("White",260);
//		b.color="White";
//		b.speed=260;
		
		b.info();
		
		Audi a=new Audi("White",100);
//		a.color="White";
//		a.speed=100;
		
		a.info();
		
		Swift s=new Swift("Red",150);
//		s.color="Red";
//		s.speed=150;
		
		s.info();
		
	}

}
