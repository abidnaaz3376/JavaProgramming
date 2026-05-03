package day17;

public class DataConversionMethods {

	public static void main(String[] args) 
	
	{
		//Scenario 1  String---> int, double, float, boolean, char
		
		//String---->int
		/*String s="12345";
		Integer.parseInt(s);
		System.out.println(s);
		
		String s1="10";
		String s2="20";
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));
		*/
		
		//String---> Double
		/*String s="10.5";
		System.out.println(Double.parseDouble(s));
		*/
		
		//String ---> Float
		/*String s="20.56789954F";
		System.out.println(Float.parseFloat(s));
		*/
		
		//String--->Boolean
		
		/*String s="true"; //it will return always false, if input is other then true
		System.out.println(Boolean.parseBoolean(s));*/
		
		//String---Char //not possible, to convert string to character.
		
		
		//Scenario 2 //int, double, boolean, char---->String
		
		//Int--->String
		
		int i=10;
		double d=10.5;
		boolean b=true;
		char c='A';
		
		//Int----> String
		String s=String.valueOf(i);
		System.out.println(s);
		
		//Double--->String
		
		String s1=String.valueOf(d);
		System.out.println(s1);
		
		//Boolean---> String
		
		String s2=String.valueOf(b);
		System.out.println(s2);
		
		
		//Char--->String
		
		String s3=String.valueOf(c);
		System.out.println(s3);
		
		

	}

}
