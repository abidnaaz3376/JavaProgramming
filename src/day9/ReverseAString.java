package day9;

public class ReverseAString {

	public static void main(String[] args) 
	
	{
		// Approach 1 length, charAt method
		
		/*String s="welcome";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--) 
		{
			rev=rev+s.charAt(i);
		}
			System.out.println(rev);  //emoclew
*/
		
		//Approach 2- without using any string methods
		/*
		String s="welcome";
		String rev="";
		char a[]=s.toCharArray();
		
		for(int i=a.length-1;i>=0;i--) 
		{
			rev=rev+a[i];
		}
		System.out.println("Reverse String is:"+rev); //Reverse String is:emoclew
*/
		
		//Approach 3 using string buffer class
		
		/*StringBuffer s=new StringBuffer("Welcome");
		
		System.out.println("Reverse string is:"+s.reverse());*/  //Reverse string is:emocleW

		
		//Approach 4 using string builder class
		
		StringBuilder s=new StringBuilder("Welcome");
		System.out.println("Reverse string is:"+s.reverse()); //Reverse string is:emocleW
		
		
		

		
		
	}
	
	

}
