package day2;

public class DataTypesDemo {

	public static void main(String[] args) 
	
	{
		// Numeric data types
		
		int a=100; int b=200;
		System.out.println("The value of A is:"+a);
		System.out.println("The value of B is:"+b);
		System.out.println("The Sum of both numbers is:"+(a+b));
		
		byte by=125;
		System.out.println(by );
		
		short sh=3535;
		System.out.println(sh);
		
		long l=12345776789L;  //Literal is needed
		System.out.println(l);

		
		//Decimal numbers---float, double
		
		float item_price = 15.35F; //Literal is needed
		System.out.println(item_price);
		
		
		double dbl=19.123456789;
		System.out.println(dbl);
		
		char grade ='A';
		System.out.println(grade);
		
		
		//char ch='ABC';  //invalid
		//String s= 'ABC'; //invalid
		//String s= 'A';  //invalid
		
		String name ="John";
		System.out.println(name);
		
		boolean bl=true;  //allows only true/false
		System.out.println(bl);
		
		//boolean b = "true"; //not valid
		
		//boolean b = "false"; //not valid
		
		//String s = true; //not valid
		
		
		String s ="true"; //valid
		System.out.println(s);
		
		
	}

}
