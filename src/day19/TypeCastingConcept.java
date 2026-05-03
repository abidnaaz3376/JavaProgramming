package day19;

//Up casting---converting the lower value to higher

//Down casting---Converting the higher value to lower.

public class TypeCastingConcept {

	public static void main(String[] args) 
	{
		//Up casting
		int intvalue=1000;
		long longvalue=intvalue;
		System.out.println(longvalue);
		
		float floatvalue=10.557f;
		double doublevalue=floatvalue;
		System.out.println(doublevalue);
		
		//Down casting
		long lng=1500;
		int in=(int)lng;
		System.out.println(in);
		
		
		double db=1093958944.567;
		float fl=(float)db;
		System.out.println(fl);
		
		
		//Example 3
		int i=10;
		double d=i;
		System.out.println(d);
		
		//Example 4
		double dub=100;
		int x=(int)dub;
		System.out.println(x);
		
	}

}
