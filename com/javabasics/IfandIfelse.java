package com.javabasics;

public class IfandIfelse {
	
	public static void main(String[] args) {
		int money=100;
		if(money>=100) {
			System.out.println("Watch movie have fun");
		}
		int drivingAge=18;
		if(drivingAge >=18 && drivingAge <=62) {
			System.out.println("Eligible for driving license");
		} else {
			System.out.println("Not eligible for license");
		}
		int num=1;
		if(num>=22 && num<=32) {
			System.out.println("In Range");
		} 
		
		else {
			System.out.println("Not in range");
		}
	}

}
