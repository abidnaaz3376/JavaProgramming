package day7;

import java.util.Scanner;

public class EnterMultipleNumbersFromKeyboards {

	public static void main(String[] args) 
	
	{
		Scanner sc=new Scanner(System.in);
		
		/*System.out.println("Enter your first number is:");
		int num1=sc.nextInt();
		System.out.println("First entered number is:"+num1);
		
		System.out.println("Enter your second number is:");
		int num2=sc.nextInt();
		System.out.println("Second entered number is:"+num2);
		
		System.out.println("Enter your Third number is:");
		int num3=sc.nextInt();
		System.out.println("Third entered number is:"+num3);
		
		System.out.println("Addition of the three entered number is:"+(num1+num2+num3));
		*/
		
		System.out.println("Enter your name:");
		String name=sc.next();
		System.out.println("Your name is:"+name);
		
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		System.out.println("Your age is:"+age);
		
		
		System.out.println("Unkown value enter:");
		Object obj=sc.next();
		System.out.println("Enter unkown value is:"+obj);
		
	}

}
