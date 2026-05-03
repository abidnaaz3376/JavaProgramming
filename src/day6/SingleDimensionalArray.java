package day6;

/*
 * 1) Declare an array
 * 2) Add values into array
 * 3) Find size(length) of an array
 * 4) Read single value from an array
 * 5) Read multiple value from an array
 */

public class SingleDimensionalArray {

	public static void main(String[] args) 
	
	{
		// 1) Declare an array
		//Approach 1
		/*int a[]=new int[5];
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;*/
		
		//Approach 2
		int a[]= {100,200,300,400,500};
		
		//3) Find size(length) of an array
		System.out.println("Length of an array:"+(a.length));
		
		// 4) Read single value from an array
		System.out.println(a[4]); //here 4 is index
		
	//	* 5) Read all values from an array
		
		/*for(int i=0; i<a.length; i++) 
		{
			System.out.println(a[i]);
		}*/
		
		for(int x:a)	
		{
			System.out.println(x);
		}
		
	}

}
