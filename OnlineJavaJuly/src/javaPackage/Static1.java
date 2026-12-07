package javaPackage;
public class Static1 {
	int x=500;	//Global Variable
	String s="Hello Dear";//Global Variable
	static int y=100; //Static  Variable
	//static method
	public static void method1()
	{
		String x="Hi";//Local Variable
		System.out.println(x); //calling x variable
	}
	//non static method
	public void method2()
	{
		int i=100;//Local variable
		System.out.println(i);
	}
	public static void main(String[] args) 
	{
		Static1 st1=new Static1();
		System.out.println(st1.x);
		System.out.println(st1.s);
		//System.out.println(Static1.y);
		System.out.println(y);
		//Static1.method1();
		method1();
		st1.method2();

	}

}
