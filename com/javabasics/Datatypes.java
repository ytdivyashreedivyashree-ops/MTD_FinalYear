package com.javabasics;

public class Datatypes {

	public static void main(String[] args) {
		char ch = 48;
		System.out.println(ch);
		ch=65;                 //char takes
		System.out.println(ch);

		byte b = 127;
//		byte b = 328;  byte have range of -128 to +128
		short s = 32767;
//		short s= 32768;
		
		System.out.println(b);
		System.out.println(s);

//		int i=636454519; // int takes only 9 digits
		
		long i=6364545194L;  //long take more than 9 digits but have to mention letter 'l' or 'L'
		System.out.println(i);
		
		//auto widening
		byte a=32;
		int c=a;
		System.out.println(c);
		
		//explicit narrowing
		int e=32;
		byte d=(byte)e;
		System.out.println(d);
	}

}
