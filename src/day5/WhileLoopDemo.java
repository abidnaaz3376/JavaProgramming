package day5;

public class WhileLoopDemo {

	public static void main(String[] args) 
	
	{
		// Example 1: Print 1 to 10 numbers
		
		/*int i=1;   //Initialization
		
		while(i<=10)  //condition
		{
			System.out.println(i);
			i++;   //inc
		}*/
		
		//Example 2: Print Hello message 10 times
		
		/*int i=1;
		
		while(i<=10) 
		{
			System.out.println("Hello");
			i++;
		}*/
		
		//Example 3: Print only even numbers between 1 to 10
		//Approach 1
		/*int i=2;
		
		while(i<=10) 
		{
			System.out.println(i);
			i+=2;
		}*/
		/*
		int i=1;
		while(i<=10) 
		{
			if(i%2==0) 
			{
				System.out.println(i);
			}
			i++;
		}*/
		
		//Example print 1 to 10 with even or odd
		
		/*int i=1;
		while(i<=10) 
		{
			if(i%2==0) 
			{
				System.out.println(i+":Even number");
			}
			else 
			{
				System.out.println(i+":Odd number");
			}
			i++;
		}*/
		
		//Example 5: Print 1 to 10 in descending order

		int i =10;
		while(i>=1) 
		{
			System.out.println(i);
			i--;
		}
	}

}
