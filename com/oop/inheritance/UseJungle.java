package com.oop.inheritance;

class Animal {
	int legs;
	String sound;
	


	@Override
	public String toString() {
		return "Animal [legs=" + legs + ", sound=" + sound + "]";
	}



	public Animal(int legs, String sound) {
		super();
		this.legs = legs;
		this.sound = sound;
	
	}

}

class Tiger extends Animal{

	public Tiger(int legs, String sound) {
		super(legs, sound);
	}
	
}

class Kangaroo extends Animal{

	int hands;
	public Kangaroo(int legs, String sound, int hands) {
		super(legs, sound);
		this.hands=hands;
		
	}
	@Override
	public String toString() {
		return super.toString()+"[hands=" + hands + "]";
	}
	

}

class Human extends Animal{
	int hands;

	public Human(int legs, String sound, int hands) {
		super(legs, sound);
		this.hands = hands;
		
	}

	@Override
	public String toString() {
		return super.toString()+"[hands=" + hands + "]";
	}

	
}

public class UseJungle {

	public static void main(String[] args) {

		Animal a=new Tiger(4,"Roars");
		System.out.println(a);
		a=new Kangaroo(2,"Roars",2);
		System.out.println(a);
		a=new Human(2,"Speak",2);
		System.out.println(a);
		
	}

}
