package day12;

public class AdderMain {

	public static void main(String[] args) 
	
	{
		Adder addobj=new Adder();
		addobj.sum(); //1
		addobj.sum(100, 200); //2
		addobj.sum(100, 20.50); //3
		addobj.sum(10.75, 200); //4
		addobj.sum(10, 20, 30); //5

	}

}
