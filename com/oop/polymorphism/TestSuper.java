package com.oop.polymorphism;

class Parent{
	int age;

	public Parent(int age) {
		this.age = age;
		System.out.println("Parent() is done");
	}
	
}

class Child extends Parent{
	public Child(int age) {
		super(age);
		System.out.println("Child() is done");
		
	}
}
public class TestSuper {

	public static void main(String[] args) {

		Child p=new Child(9);
		System.out.println(p.age);
	}

}
