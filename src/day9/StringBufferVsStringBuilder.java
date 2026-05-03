package day9;

public class StringBufferVsStringBuilder {

	public static void main(String[] args) 
	
	{
		//String--immutable
		/*
		String s="Welcome";
		s.concat("to java");
		
		System.out.println(s); //Welcome--immutable--we can not change it.*/
		
		//StringBuffer---Mutable
		/*
		StringBuffer s=new StringBuffer("Welcome");
		s.append("to java");
		System.out.println(s);  //Welcometo java
		*/
		
		//StringBuffer---Mutable
		
		StringBuilder s=new StringBuilder("Welcome");
		s.append("to java");
		System.out.println(s);  //Welcome to java //mutable so we can change it
		
		
		
	}

}
