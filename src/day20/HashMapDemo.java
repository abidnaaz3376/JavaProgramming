package day20;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

//HashMap--->Access Implemented Map Interface
//1) Data can be stored in the form of key, value pairs
//2) Key is uniuqe, but we can have duplicate values.
//3) Insertion order not preserved (Index not functional)

public class HashMapDemo {

	public static void main(String[] args) 
	{
		//Declaration
		HashMap hm=new HashMap();
		//Map hm=new HashMap();
		//HashMap <Integer, String> hm=new HashMap <Integer, String> ();
		
		//Add data into Hash Map set
		hm.put(101,"Jhon");
		hm.put(102,"Scoty");
		hm.put(103,"Pavan");
		hm.put(104,"Abid");
		hm.put(101,"Jhon");
		
		//Print all HashMap set data
		System.out.println(hm); //{101=Jhon, 102=Scoty, 103=Pavan, 104=Abid} //duplicates key not shown.
		
		//Print size of the hashmap
		System.out.println(hm.size()); //4
		
		//Remove a specific pair,---> by giving key we can remove pair
		hm.remove(104);
		//After removing print hashmap set
		System.out.println(hm); //{101=Jhon, 102=Scoty, 103=Pavan}
		
		//Access value of the key
		System.out.println(hm.get(101)); //Jhon
		
		
		//Get all the keys
		System.out.println(hm.keySet());	 //[101, 102, 103]
		
		//Get all the values
		System.out.println(hm.values());  //[Jhon, Scoty, Pavan]
		
		//Retrieve both the keys and values in the hashmap set
		
		System.out.println(hm.entrySet()); //[101=Jhon, 102=Scoty, 103=Pavan]
		
		//Reading Data from Hash Map
		//Classic for loop not possible because index not preserved.
		
		//Using enhanced for loop
		
		/*for(Object x:hm.keySet()) 
		{
			System.out.println(x+ "   "+hm.get(x));
		}*/
		
		//Using Iterator
		
		Iterator it=hm.entrySet().iterator();
		while(it.hasNext()) 
		{
			Entry<Integer, String>entry=(Entry<Integer, String>) it.next();
			System.out.println(entry.getKey()+"   "+entry.getValue());
		}
		
		//clear the HaspMap set
		hm.clear();
		System.out.println(hm); //{}
	}

}
