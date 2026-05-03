package day7;

import java.util.Arrays;

public class SortingElementsInArray {

	public static void main(String[] args) 
	
	{
		int a[]= {1200,3000,2400,200,400,600};
		
		System.out.println("Before sorting");
		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);
		System.out.println("After sorting........");
		System.out.println(Arrays.toString(a));

	}

}
