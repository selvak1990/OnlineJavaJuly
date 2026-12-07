package javaPackage;
public class RelationalOperator2 {
	public static void main(String[] args) {
		int a=300;//Local Variable
		int b=300;//Local Variable
		if(a!=b)
		{
			System.out.println("a is not equal to b");
		}
		else
		{
			System.out.println("a is equal to b");
		}
		String s="HELLO";
		String s1="hello";
		//String Comparison 1st way
		if(s==s1)
		{
			System.out.println("s and s1 are equal");
		}
		else
		{
			System.out.println("s and s1 are not equal");
		}
		//String Comparison 2nd way
		if(s.equals(s1))
		{
			System.out.println("s and s1 are equal");
		}
		else
		{
			System.out.println("s and s1 are not equal");
		}
		//String Comparison 3rd way
		
		if(s.equalsIgnoreCase(s))
		{
			System.out.println("s and s1 are equal");
		}
		else
		{
			System.out.println("s and s1 are not equal");
		}
			
	}

}
