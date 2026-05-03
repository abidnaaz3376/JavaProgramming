package day11;

public class Student 

{
	int stid;
	String sname;
	char grade;
	
	void PrintStudentData() 
	{
		System.out.println(stid+" "+sname+" "+grade);
	}  

	void setStudentData(int id, String name, char gr)
	
	{
		
		stid=id;
		sname=name;
		grade=gr;
	
		//System.out.println(stid+" "+sname+" "+grade);
	
	}
	
	Student(int id, String name, char gr)
	{
		stid=id;
		sname=name;
		grade=gr;
		
	}
	
	
		
	
}
