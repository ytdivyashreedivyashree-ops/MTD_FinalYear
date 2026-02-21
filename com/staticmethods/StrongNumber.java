package com.staticmethods;

public class StrongNumber {

	public static void main(String[] args) {
		
		int given=145;
		boolean check=checkStrongNo(given);
		if(check) 
			System.out.println("Given No: "+given+"is strong");
		else
			System.out.println("Not a strong number");

	}

	private static boolean checkStrongNo(int given) {
		
		int output=0;
		int n=given;
		while(given>0) {
			int remainder=given%10;
			int fact=factorial(remainder);
			System.out.println("Factorial of:"+remainder+"="+fact);
			output=output+fact;
			given = given/10;
			
		}
		return n ==output;
	}

	private static int factorial(int remainder) {
		
		int prod=1;
		for(int i=1;i<=remainder;i++)
		{
			prod=prod*i;
			
		}
		return prod;
	}

}
