package day13;

public class StaticMain {

	public static void main(String[] args)
	
	{
		//1) static method can directly access the static stuff without creating object
		System.out.println(StaticMethod.a);
		StaticMethod.m1();
		//for non static variables and methods its not possible
		//System.out.println(b);
		//m2();
				
		//2) Static method can access non static stuff through the object
				
		StaticMethod st=new StaticMethod();
		//st.m2();
		//System.out.println(st.b);
				
		//3) non-static methods can access everything directly
				
		st.m();

	}

}
