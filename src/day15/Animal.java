package day15;

public class Animal {
	
	String color="white";
	
	void eat() 
	{
		System.out.println("eating...........");
	}
}	
	
class Dog extends Animal
	
{
		
	
	String color="Black";
	
	void displaycolor() 
	{
		System.out.println(super.color);
		
	}
	
	void eat() 
	{
		//System.out.println("bread eating......");
		super.eat();
	
	}
	
}


