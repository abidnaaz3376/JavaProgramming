package day18;

public class MultipleCatchBlocks {

	public static void main(String[] args) 
	
	{
		
		
			try {
				String s=null;
				System.out.println(s.length());
			}
			/*catch(ArithmeticException e) 
			{
				System.out.println("Exception Handled...");
				System.out.println(e.getMessage());
			}
			catch(NullPointerException e) 
			{
				System.out.println("Exception Handled...");
				System.out.println(e.getMessage());
			}
			catch(NumberFormatException e) 
			{
				System.out.println("Exception Handled...");
				System.out.println(e.getMessage());
			}*/
			catch(Exception e) 
			{
				System.out.println("Exception Handled...");
				System.out.println(e.getMessage());
			}
			
			System.out.println("Program is finished......");

	}

}
