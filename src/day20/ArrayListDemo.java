package day20;

//ArrayList --> a class implemented Array List interface (interface collection must fulfil this four point criteria)
//1) Can accept heterogenious data for accpeting the homo geneious need to specify type
//2) Insertion order---> preserved (Index supported)
//3) Duplicates elements---> allowed
//4) Multiple null  allowed

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args)
	
	{
		//Declaration
		ArrayList mylist=new ArrayList();
		//List mylist=new ArrayList();
		//ArrayList <String>mylist=new ArrayList<String>();
		
		//Adding Hetrogenious data
		mylist.add(100);
		mylist.add(10);
		mylist.add(10.5);
		mylist.add("Welcome");
		mylist.add('A');
		mylist.add(true);
		mylist.add("Selenium");
		mylist.add(null);
		mylist.add(null);
		mylist.add(null);
		
		//Printing size of arraylist
		System.out.println(mylist.size());
		
		//Print the arraylist
		System.out.println("Printing data from ArrayList:" + mylist); //[100, 10, 10.5, Welcome, A, true, Selenium, null, null, null]
		
		//Remove element from arraylist
		
		mylist.remove(6); //Here is the 6 is index element.
		System.out.println("Printing data After removing element from ArrayList:" + mylist); //[100, 10, 10.5, Welcome, A, true, null, null, null]
		
		//Insert element in the array list
		
		mylist.add(6, "Playright");
		System.out.println("After insertion:"+mylist); //[100, 10, 10.5, Welcome, A, true, Playright, null, null, null]
		
		//Modifying element in the array list (modify/replace/change)
		mylist.set(6, "python");
		System.out.println("After modifying:"+mylist); //[100, 10, 10.5, Welcome, A, true, python, null, null, null]
		
		//print specific element from the array list
		System.out.println(mylist.get(4)); //A
		
		//Get All element in the Array list.
		
		//Approach 1
		/*for(int i=0; i<=mylist.size()-1; i++) 
		{
			System.out.println(mylist.get(i));
		}*/
		
		//Appraoch 2
		/*for(Object x:mylist) 
		{
			System.out.println(x);
		}*/
		
		//Approach 3
		Iterator it=mylist.iterator();
		
		while(it.hasNext()) 
		{
			System.out.println(it.next());
		}
		
		//Check Arraylist is empty or not
		System.out.println(mylist.isEmpty()); //false
		
		//Remove all the elements or specific elements from Array list
		ArrayList mylist2=new ArrayList();
		mylist2.add(100);
		mylist2.add(null);
		System.out.println(mylist.removeAll(mylist2)); //true
		
		System.out.println("After removing the elements:"+mylist);  //[10, 10.5, Welcome, A, true, python]
		
		//If want to clear whole array list can use array list clear method
		
		mylist.clear();
		System.out.println("After clearing printing the arraylist:"+mylist); //[]
		
		

		
		
	}

}
