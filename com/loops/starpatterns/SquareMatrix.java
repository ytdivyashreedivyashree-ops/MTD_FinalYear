package com.loops.starpatterns;

public class SquareMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=3;i++) 
			System.out.print("* ");
		System.out.println("@");
		
		for(int i=1;i<=3;i++) 
			System.out.print("* ");
		System.out.println("@");
		
		for(int i=1;i<=3;i++) 
			System.out.print("* ");
		System.out.println("@");
		System.out.println("=========================================================================================================");
		
		int n=3;
		for(int row=1;row<=n;row++) {
			for(int i=1;i<=n;i++) 
				System.out.print("* ");
			System.out.println("@");
		}
	}

}
