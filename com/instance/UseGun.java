package com.instance;

public class UseGun {

	public static void main(String[] args) {
		Gun g1=new Gun("Pistol",6);
//		g1.name="Pistol";
//		g1.bullets=6;
		
		g1.shoot();
		
		
		Gun g2=new Gun("AK47",12);
//		g2.name="AK47";
		
		g2.shoot();

	}

}
