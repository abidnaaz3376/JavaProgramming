package day19;

class parent
{
	String s="john";
	void m1() 
	{
		System.out.println("This is m1 method from parent class");
	}
}
class child extends parent
{
	int x=100;
	void m2() 
	{
		System.out.println("This si m2 method from child class");
	}


}

public class TypeCastingObject1 {

	public static void main(String[] args) {
		
		
		/*child c=new child();
		System.out.println(c.s); //parent
		c.m1(); //parent
		System.out.println(c.x); //child
		c.m2();  //child
		*/
		/*parent p= new child(); //up casting
		System.out.println(p.s);
		p.m1();
		//System.out.println(p.x); //we can not access
		//p.m2();
		*/
		//down casting
		parent p=new parent();
		child c= (child)p;
		System.out.println(p.s);
		p.m1();
		System.out.println(c.x);
		c.m2();
		System.out.println(c.s);
		c.m1();
		
		

	}

}
