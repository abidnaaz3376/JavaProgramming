package day3;

public class TernaryOperators {

	public static void main(String[] args) 
	
	{
		// Var = exp? result 1: result 2
		
		//example 1
		
		int a=100, b=200;
		
		/*int x =( a>b)?a:b;
		
		System.out.println(x); //200;
		*/
		
		//example 2
		
		/*int x = (1==1)? a:b;
		System.out.println(x); //100
		
		*/
		
		//Example 3
		int person_age=30;
		String res=(person_age>=18)? "Eligible" :"Not eligible";
		System.out.println(res);  //Eligible

		

	}

}
