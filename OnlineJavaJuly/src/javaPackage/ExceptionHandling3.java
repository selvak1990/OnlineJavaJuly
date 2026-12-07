package javaPackage;
public class ExceptionHandling3 {
	public static void main(String[] args) {
	
		try
		{
				int j=10/0;
		}
		catch (Exception e) {
		}
		finally {
			System.out.println("finally excecuted -Exception Handled");
		}
					
		try
	{
			int i=10/0;
	}
		 finally 	
		 {
			System.out.println("finally excecuted -Exception Not Handled");
			System.out.println(2+3);
		}
	
		
	}
	
}
