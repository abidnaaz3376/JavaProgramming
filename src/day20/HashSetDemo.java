package day20;

//Hashset --> a class implemented set interface (interface collection must fulfil this four point criteria)
//1) Can accept heterogenious data for accpeting the homo geneious need to specify type
//2) Insertion order--->Not preserved (Index not supported)
//3) Duplicates elements---> Not allowed
//4) Multiple null not allowed/only single null is allowed

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) 
	
	{
		//Declaration
		HashSet mylist=new HashSet();
		//List mylist=new HashSet();
		//HashSet <String>mylist=new HashSet<String>();
		
		//Adding Hetrogenious data
		mylist.add(100);
		mylist.add(200);
		mylist.add(10.5);
		mylist.add("Welcome");
		mylist.add(100);
		mylist.add('A');
		mylist.add(null);
		mylist.add(null);
		
		//Print Hash set list
		System.out.println("Printing the Hashset list:"+mylist); //[null, A, 100, 10.5, 200, Welcome]
		
		
		//Remove specific element
		System.out.println(mylist.remove(10.5));
		
		//After removing hash list print
		System.out.println("After removing hash list:"+mylist); //[null, A, 100, 200, Welcome]
		
		//Insert element----not possible because doesnt support indexing
		
		//Access specific element---->not possible directly due to index not supporting, but first change hash set into array list then access
		ArrayList al=new ArrayList(mylist);
		System.out.println(al.get(2)); //100
		
		//Read all the element in to the hash set
		//classic for loop not possible because index is not supported
		//using enhanced for loop
		/*for(Object x:mylist) 
		{
			System.out.println(x);
		}
		*/
		//Using iterator
		Iterator <Object>it=mylist.iterator();
		
		while(it.hasNext()) 
		{
			System.out.println(it.next());
		}
		
		//Size of Hash set
		System.out.println(mylist.size()); //5
		
		//Check HashSet is empty or not
		System.out.println(mylist.isEmpty()); //false
		
		//clear method for emptying the hash set
		
		mylist.clear();
		System.out.println("After clearing:"+mylist); //[]
		
		
	}

}
