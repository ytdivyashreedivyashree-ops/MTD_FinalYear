package com.oop.abstraction;

interface Prey {
	void run();
}

interface Predator {
	void hunt();
}

class Lion implements Predator {

	@Override
	public void hunt() {
		System.out.println("Lion hunts it pray");
	}

}

class Fish implements Predator, Prey {


	String type;
	

	public Fish(String type) {
		super();
		this.type = type;
	}

	@Override
	public void run() {
		System.out.println(type+" is pray for Shark");
	}

	@Override
	public void hunt() {
		System.out.println(type+" hunt the small creatures");
	}
}

public class ImplementMultipleInheritance {

	public static void main(String[] args) {

		Predator predator=new Lion();
		predator.hunt();
		
		Prey prey=new Fish("Small fish");
		prey.run();
		
		Predator p2=new Fish("Sharks");
		p2.hunt();
		
		
		
		
	}

}
