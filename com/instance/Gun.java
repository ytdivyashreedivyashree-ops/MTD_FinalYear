package com.instance;

public class Gun {

	String name;
	int bullets;
	
	public Gun(String name, int bullets) {
		super();
		this.name = name;
		this.bullets = bullets;
	}

	public void shoot() {
		System.out.println("Name:"+this.name);
		for(int i=0;i<this.bullets;i++) {
			System.out.println("dishkav ...dishkav...");
		}
	}
//	public static void main(String[] args) {
//		
//
//	}

}
