package com.oop.abstraction;

abstract class Vehicle {

}

class Bike extends Vehicle {
}

class Car extends Vehicle {
}

class Lorry extends Vehicle {
}

public class UseVehicle {

	public static void main(String[] args) {

		Vehicle v = new Bike();
		System.out.println(v);
		v = new Car();
		v = new Lorry();
		
//		Car car=(Car) v;    //runtime error called java.lang.ClassCastException:
		
		if(v instanceof Bike)
		{
			System.out.println("It has bike");
			Bike b=(Bike)v;
			System.out.println(b);
		} else if(v instanceof Car) {

			System.out.println("It has car");
			Car c=(Car)v;
			System.out.println(c);
		}
		else {
			System.out.println("It has lorry");
			Lorry l=(Lorry)v;
			System.out.println(l);
		}
//		Bike b = new Bike();
//		Car c = new Car();
//		Lorry l = new Lorry();

	}

}
