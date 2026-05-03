package day16;

interface Shape
{
	int length=10; //by default static & final
	int width=20;  //by default static & final
	
	void cicle(); //abstract method
	
	default void square() 
	{
		System.out.println("This is square....default method");
	}
	static void rectangle() 
	{
		System.out.println("This is rectangle....Static method");
	}
}



public class Interfacedemo implements Shape
{
	
	 void circle() 
	{
		System.out.println("This is circle-- abstract method...");
	}
	
	void triangle() 
	{
		System.out.println("This is triangle......");
	}

	public static void main(String[] args) 
	
	{
		Interfacedemo idobj=new Interfacedemo();
		idobj.cicle();
		idobj.square();
		idobj.triangle();
		Shape.rectangle();

	}

	@Override
	public void cicle() {
		// TODO Auto-generated method stub
		
	}

	
		
	

}
