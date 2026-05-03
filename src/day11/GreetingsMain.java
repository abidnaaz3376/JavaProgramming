package day11;

public class GreetingsMain {

	public static void main(String[] args) 
	
	{
		Greetings gr=new Greetings();
		gr.m1(); //Helloo....
		String s=gr.m2();
		System.out.println(s); //Hello how are you?
	
		gr.m3("Abid"); //Hello:Abid
		String s1=gr.m4("Abid");
		System.out.println(s1);
		


	}

}
