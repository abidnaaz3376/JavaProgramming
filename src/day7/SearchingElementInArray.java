package day7;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class SearchingElementInArray {

	public static void main(String[] args) 
	
	{
	 //Searching element in a array
		
		int a[]= {10,20,30,40,50};
		
		int search_element=30;
		boolean status=false;  //false assume not found, true --found
		
		/*for(int i=0; i<a.length;i++) 
		{
			if(a[i]==search_element) 
			{
				System.out.println("Element found");
				status=true;
				break;
			}
		}
		if(status==false) 
		{
		System.out.println("Element Not found");
		}*/
		
		for(int x:a) 
		{
			if(x==search_element) 
			{
				System.out.println("Element found");
				status=true;
				break;
			}
		}
		if(status==false) 
		{
			System.out.println("Element not found");
		}

	}

}
