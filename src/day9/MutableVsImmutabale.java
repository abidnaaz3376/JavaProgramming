package day9;

import java.util.Arrays;

public class MutableVsImmutabale {

	public static void main(String[] args) 
	
	
	{
		// Mutable---We can change
		
		int a[]= {20,10,40,30,50};
		
		System.out.println(Arrays.toString(a)); //[20, 10, 40, 30, 50]

		
		Arrays.sort(a); //mutable
		
		System.out.println(Arrays.toString(a)); //[10, 20, 30, 40, 50]

		//immutable-- we can not change
		
		String s=new String("Welcome");
		
		System.out.println(s);
		s.concat("to java"); 
		
		String concatstring=s.concat("to java");
		System.out.println(s); //Welcome
		
		System.out.println(concatstring);  //Welcometo java



	}

}
