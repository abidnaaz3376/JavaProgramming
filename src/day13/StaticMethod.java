package day13;

public class StaticMethod {
	
	static int a=10; //static variable
	int b=20;  //non static variable
	
	static void m1() //static method
	{
		System.out.println("This is m1 static method........");
	}
	
	void m2() //non static method
	{
		System.out.println("This is m2 non static method.........");
	}
	
	void m() //non-static method
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
		
	}

	/*public static void main(String[] args) 
	
	{ 
		//1) static method can directly access the static stuff without creating object
		//System.out.println(a);
		//m1();
		//for non static variables and methods its not possible
		//System.out.println(b);
		//m2();
		
		//2) Static method can access non static stuff through the object
		
		StaticMethod st=new StaticMethod();
		//st.m2();
		//System.out.println(st.b);
		
		//3) non-static methods can access everything directly
		
		st.m();

	}*/

}
