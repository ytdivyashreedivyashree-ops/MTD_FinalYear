package com.oop.inheritance;


class Parent{
	public void talent() {
		System.out.println("Study hard get job");
	}
}

class Child extends Parent {

	@Override
	public void talent() {
		System.out.println("Work on your hobby enjoy life");
	}
	
}
class Child2 extends Parent{

	@Override
	public void talent() {
		// TODO Auto-generated method stub
		System.out.println("Listen to the music.Enjoy yourself!");
	}
	
}

class Child3 extends Parent{

	
	@Override
	public void talent() {
		System.out.println("Dance is all about devotion");
	}

	public void dance() {
		System.out.println("Dance is not just an talent.it is a passion");
	}
	
}
public class UseOverriding {

	public static void main(String[] args) {
		Parent p=new Child();
		p.talent();
		
		Parent p1=new Child2();
		p1.talent();
		
		Parent p2=new Child3();
		p2.talent();
		
		Child3 c=new Child3();
		c.dance();

	}

}
