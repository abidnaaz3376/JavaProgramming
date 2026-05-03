package day18;

import java.util.Scanner;

public class HandleException {

	public static void main(String[] args) 
	
	{
	
				Scanner sc=new Scanner(System.in);
				System.out.println("Please enter a number....");
				
				int num=sc.nextInt();
				try {
				System.out.println(100/num); //arthematicnumberbondexception
				}
				catch(ArithmeticException e) 
				{
					System.out.println("Invalid Data");
				}
				System.out.println("Program is executed....");
				System.out.println("Program is finished....");

	}

}
