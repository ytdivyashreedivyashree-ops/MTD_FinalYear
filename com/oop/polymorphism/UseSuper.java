package com.oop.polymorphism;

class A{
	A(){
		System.out.println("From A Constructor");
	}
}

class B extends A{
	public B() {
		System.out.println("From B Constructor");
	}
}
public class UseSuper {

	@SuppressWarnings("unused")
	public static void main(String[] args) {

		B obj = new B();
		
	}

}
