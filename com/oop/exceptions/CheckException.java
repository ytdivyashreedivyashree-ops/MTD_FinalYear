package com.oop.exceptions;

class A {
	int m = 3;

	@Override
	public String toString() {

		return "Hello this is an experiment";
	}
}

class Bank {
	String name;
	double balance;

	public Bank(String name, double balance) {
		super();
		this.name = name;
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "Bank [name=" + name + ", balance=" + balance + "]";
	}

}

class X {
}

class Y extends X {
}

public class CheckException {

	@SuppressWarnings({ "unused", "null" })
	public static void main(String[] args) {

		System.out.println(1);
		System.out.println(2);
		// System.out.println(3/0); //arithmetic exception
		try {
			Y obj = (Y) new X();

			String s = null;
			System.out.println(s.charAt(1));
			System.out.println(3 / 0);
			;
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		} catch (NullPointerException e) {
			System.out.println(e.getMessage());
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println(4);
		System.out.println("================");

//		A obj1=null //null pointer exception
		A obj = new A();
		System.out.println(obj.m);
		System.out.println(obj);
		System.out.println(obj.toString());


		Bank b = new Bank("AXIS", 55000);
		System.out.println(b);

	}

}
