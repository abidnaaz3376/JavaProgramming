package day8;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args)
	
	{
		String s="welcome";
		
		//length---return length of the strings
		
		System.out.println(s.length());
		System.out.println("welcome".length());
		
		//concat---joining strings
		
		String s1="Welcome";
		String s2="to java";
		String s3="automation";
		System.out.println(s1+s2); //Welcometo java
		
		System.out.println(s1.concat(s2)); //Welcometo java
		
		System.out.println(s1+s2+s3); //Welcometo javaautomation
		
		System.out.println(s1.concat(s2).concat(s3)); //Welcometo javaautomation
		System.out.println(s1.concat(s2+s3)); //Welcometo javaautomation
		System.out.println("welcome"+"to java"); //welcometo java
		System.out.println("welcome".concat("to java")); //welcometo java
		
		//trim()--remove spaces right and left side
		
		s="      welcome      ";
		System.out.println(s); //      welcome 
		System.out.println("Length of string before triming:"+s.length()); //Length of string before triming:19
		System.out.println(s.trim()); //welcome
		System.out.println("After terming length of the string:"+s.trim().length());  //After terming length of the string:7
		
		//charAt()-returns a character from the string base on the index
		
		s="welcome";
		System.out.println(s.charAt(3)); //c
		System.out.println(s.charAt(0)); //w
		
		//contains()---returns true/false
		System.out.println(s.contains("wel")); //true
		System.out.println(s.contains("come")); //true
		System.out.println(s.contains("Wel"));  //false
		System.out.println(s.contains("COME")); //false
		System.out.println(s.contains("welme")); //false
		
		
		//equals, equalsIgnoreCase()-compare strings
		
		s1="welcome";
		s2="welcome";
		
		System.out.println(s1==s2); //true
		System.out.println(s1.equals(s2)); //true
		System.out.println(s1.equals("Welcome")); //false due to upper case
		
		System.out.println(s1.equalsIgnoreCase("WelcOME")); //TRUE--IGNORE UPPER OR LOWWER CASE SENSTIVITY
		
		//Replace()--replace single /multiple (sequence) of characters in a string
		
		s="welcome to selenium java selenium pyathon selenium c#";
		System.out.println(s.replace('e', 'x'));  //wxlcomx to sxlxnium java sxlxnium pyathon sxlxnium c#
		
		System.out.println(s.replace("selenium", "Playwright")); //welcome to Playwright java Playwright pyathon Playwright c#
		
		//substring()-- extract substring from the main string
		//starting index-0
		//ending index-1
		
		s="selenium";
		System.out.println(s.substring(1, 5));  //elen
		System.out.println(s.substring(0, 3));  //sel
		
		
		//touppercase( )  tolowercase()
		s="welcome";
		System.out.println(s.toUpperCase()); //WELCOME
		System.out.println(s.toLowerCase()); //welcome
		
		//split()---split the string into multiple parts based on the delimeter
		
		s="abc@gmail.com";
		String a[]=s.split("@");
		System.out.println(a[0]); //abc
		System.out.println(a[1]); //gmail.com
		
		//ex1
		String amount="$15,20,55"; //exp 152055
		System.out.println(amount.replace("$", "")); //15,20,55
		System.out.println(amount.replace("$", "").replace(",", "")); //152055
		
		
		//ex2
		s="abc,123@xyz";
		System.out.println(s.replace(",", "").replace("@", "")); //abc123xyz
		
		String arr1[]=s.split(",");
		System.out.println(Arrays.toString(arr1)); //[abc, 123@xyz]
				
		String arr2[]=arr1[1].split("@");
		System.out.println(Arrays.toString(arr2)); //[123, xyz]
		
		System.out.println(arr1[0]); //abc
		System.out.println(arr2[0]); //123
		System.out.println(arr2[1]); //xyz
		
		//ex3
		s="abc 123";
		String arr[]=s.split(" ");
		System.out.println(Arrays.toString(arr)); //[abc, 123]
		
		// * % & ( )-you can not use as delimeters
		
		//ex4
		String name="John Kenedy";
		System.out.println(name.contains("john")); //false case senstive
		System.out.println(name.replace("J", "j").contains("john")); //true
		System.out.println(name.toLowerCase().contains("john")); //true

		
		



	}

}
