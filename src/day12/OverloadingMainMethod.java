package day12;

public class OverloadingMainMethod {
	
	void main(int x) 
	{
		System.out.println(x);
	}
	void main(String s)
	{
		System.out.println(s);
	}
	void main(String s1, String s2) 
	{
		System.out.println(s1+s2);
	}

	public static void main(String[] args) {
		OverloadingMainMethod ovr=new OverloadingMainMethod();
		ovr.main(101);
		ovr.main("Welcome");
		ovr.main("John", "Kendey");

	}

}
