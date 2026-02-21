package com.javabasics;

public class Elseifladder {

	public static void main(String[] args) {
		int num=23;
		if(num>=22 && num<=32)
		{
		 System.out.println("In range");	
		} else if(num<22) {
			System.out.println("Below range");
		} else {
			System.out.println("Out of range");
		}
		
		int age=23;
		if(age>=22 && age<=32)
		{
		 System.out.println("Eligible for marriage");	
		} else if(age<22) {
			System.out.println("Have some patience come when u reach 22");
		} else {
			System.out.println("U have a lot of patience try ur best");
		}
	}
}
