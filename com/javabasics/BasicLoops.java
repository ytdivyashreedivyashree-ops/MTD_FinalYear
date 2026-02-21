package com.javabasics;

public class BasicLoops {

	public static void main(String[] args) {
	      System.out.println("===================while loop==================");
          int a=1;                   //start
          while(a<4)                 //condition
          {
        	  System.out.println(a);
        	  a++;                   //updation
          }
          System.out.println("===================do while loop==================");
          int b=3;
          do {

        	  System.out.println("b:"+b);
        	  b++;
          }while(b<4);
          System.out.println("===================for loop==================");
          for(int i=1;i<4;i++)
          {
        	  System.out.println("i: "+i);
          }
          for(int i=0;i<3;i++)
          {
        	  System.out.println("* * * \n");
        	  
          }
	}

}
