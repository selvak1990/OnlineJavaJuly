package javaPackage;
public class FirstProgram 
{
	int a;
	String s1;
	byte b=-127;
	int c=25;
	float f=34f;//34.0
	String s="Selva";
	// User Defined Method
	public  void bMethod() 
	{
		System.out.println("bMethod");
		System.out.println("Selva");
		System.out.println(4+3);
		System.out.println("Dhaya");
		System.out.println("******************");
	}

	// User Defined Method
	public  void aMethod() 
	{
		System.out.println("aMethod");
		System.out.println("Selva");
		System.out.println(4+3);
		System.out.println("Dhaya");
		System.out.println("******************");
	}
	public static void main(String[] args) {
		FirstProgram  first=new FirstProgram ();
		System.out.println(first.b);
		System.out.println(first.a);
		System.out.println(first.f);
		/*
		System.out.println("HelloWorld");
		System.out.println("Daya");
		System.out.println("Selva");
		System.out.println("Welcome to java class");
		System.out.println("******************");
		*/
		
		
		
	}
	
	
	
	


}
