package com.oop.inheritance;

class Father {
	String property1 = "Home";
	String property2 = "Car";

	public void talent() {
		System.out.println("Study hard and get the job");

	}
}

class Son extends Father {

}

public class UseFamily {

	public static void main(String[] args) {
		Son s = new Son();
		System.out.println(s.property1);
		System.out.println(s.property2);
		s.talent();
	}

}
