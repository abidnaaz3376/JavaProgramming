package day18;

import java.util.Scanner;

public class ExceptionsDemo {

	public static void main(String[] args) 
	
	{
		System.out.println("Program is started.......");
		
		//Example 1
		Scanner sc=new Scanner(System.in);
		/*System.out.println("Please enter a number....");
		
		int num=sc.nextInt();
		System.out.println(100/num);*/ //arthematicnumberbondexception
		
		//Example 2
		/*int arr[]=new int[5];
		
		System.out.println("Enter the postion (0-4)"); //arrayoutofbondexception
		int pos=sc.nextInt();
		
		System.out.println("Enter the Value...");
		int value=sc.nextInt();
		
		arr[pos]=value;
		
		System.out.println(arr[pos]);*/
		
		//Example 3
		
		/*String s="Welcome"; 
		int num=Integer.parseInt(s); //NumberFormatException
		System.out.println(num);
		*/
		
		//Example 4
		
		String s=null;
		System.out.println(s.length()); //NullPointerException
		
		
		
		
		System.out.println("Program is completed.......");
		System.out.println("Program is exited.......");

	}

}
