package day7;

import java.util.Arrays;

public class SortingStrings {

	public static void main(String[] args) 
	
	{
		char a[]= {'D','A','E','B'};
		
		System.out.println("Before sorting:"+Arrays.toString(a));
		
		Arrays.sort(a);
		System.out.println("After sorting:"+Arrays.toString(a));

	}

}
