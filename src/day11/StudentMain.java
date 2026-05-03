package day11;

public class StudentMain {

	public static void main(String[] args)
	{
		//Student s=new Student();
		//1) using object reference variables
		/*
		s.stid=101;
		s.sname="Abid Naaz";
		s.grade='A';
		s.PrintStudentData(); //101 Abid Naaz A
		
		//using method
		
		s.setStudentData(102,"Sajid Ali",'B');
		s.PrintStudentData();
		*/
		
		//3) Using Constructor
		Student s=new Student(101,"John",'C');
		s.PrintStudentData();
		
		
		
		
	}

}
