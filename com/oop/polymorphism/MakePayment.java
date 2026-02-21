package com.oop.polymorphism;

import java.util.Scanner;

abstract class Payment {
	protected double amount;
	protected String transactionId;

	public Payment(double amount) {
		super();
		this.amount = amount;
		this.transactionId="TXN" +System.currentTimeMillis();
	}

	public abstract void Pay();

	public void printReceipt() {
		System.out.println("transactionID: " + this.transactionId);
		System.out.println("Amount: " + this.amount);
	}
}

class UpiPayment extends Payment{
	private String upiId;

	public UpiPayment(double amount, String upiId) {
		super(amount);
		this.upiId = upiId;
	}

	@Override
	public void Pay() {
		System.out.println("Paying ₹:"+super.amount+" through upi id:"+this.upiId);
		System.out.println("UPI payment is successful");
	}
	
	
}
 class CardPayment extends Payment{
	 private String cardNumber;
	 

	 public CardPayment(double amount, String cardNumber) {
		super(amount);
		this.cardNumber = cardNumber;
	}


	 @Override
	 public void Pay() {
		 System.out.println("Paying ₹ "+super.amount+" through card ending:"+this.cardNumber.substring(this.cardNumber.length()-4));
		 System.out.println("Card Payment is successful");
	 }	 
	 
 }
public class MakePayment {

	protected int m=3;
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int i=1;
		while(i!=0) {
			System.err.println("1. UPI  2. Card  3. Exit");
			int choice=sc.nextInt();
			Payment pay=null;
			
			switch(choice) {
			case 1:pay=new UpiPayment(15346,"2333778843@ybl");
			        pay.Pay();
			        pay.printReceipt();
			        System.out.println("-----------------------------------------------------------------------------");
			        break;
			case 2: pay=new CardPayment(7655,"23989238938732");
			        pay.Pay();
			        pay.printReceipt();
			        break;
			case 3: i=0;
			        System.out.println("App is exit");
			        break;
			default: System.out.println("Invalid option");
			}
		}

	}

}
