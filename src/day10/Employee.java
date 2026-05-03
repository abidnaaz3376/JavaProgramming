package day10;

public class Employee {
	
	//variables
	int eid;
	String ename;
	String job;
	int sal;
	
	//methods
	
	void display()
	{
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(job);
		System.out.println(sal);
	}

	/*public static void main(String[] args) 
	
	{
		Employee emp1=new Employee();  //objects
		
		emp1.eid=101;
		emp1.ename="john";
		emp1.job="Manager";
		emp1.sal=5000;
		emp1.display();

		Employee emp2=new Employee();
		emp2.eid=102;
		emp2.ename="David";
		emp2.job="Enigneer";
		emp2.sal=3000;
		emp2.display();
	}*/

}
