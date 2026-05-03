package day7;

import java.util.Scanner;

public class TakingInputsFromKeyboards {

	public static void main(String[] args) 
	
	{
		// int num=20; //hard coded value
		
		Scanner sc=new Scanner(System.in);
		/*System.out.println("Enter a number");
		int num=sc.nextInt();
		System.out.println("Entered number is:"+num);
		*/
		
		//enter a decimal number
		System.out.println("Enter a decimal number:");
		double num=sc.nextDouble();
		System.out.println("Enter decimal number is:"+num);
		
		
		System.out.println("Enter a your city name:");
		String city=sc.next();
		System.out.println("Your city is:"+city);

	}

}
