package com.classmethods;

public class Communication {
	public static void main(String[] args) {
		Communication.call("Anushka","Karthikeya");
		Communication.call("Rashmika","Srujan");
	}

	private static void call(String heroine, String hero) {
		System.out.println("Heroine " +heroine+ " is continuously talking on mobile with "+hero);
		
	}

}
