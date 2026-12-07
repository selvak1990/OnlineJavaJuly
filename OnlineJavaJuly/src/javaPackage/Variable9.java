package javaPackage;

//ClassName refname=new ClassName();--->Object Creation
public class Variable9 {
	int a = 10; // Global Variable
	static int b = 15; // Static variable

	// static method
	public static void c() {
		int d = 150;// Local Variable
		System.out.println(d);// 15
	}

	// non static method
	public void e() {
		int g = 11;// Local Variable
		System.out.println(g);// 11
	}

	public static void main(String[] args) {
		int f = 100;// Local variable
		System.out.println(f);// 100
		// static member calling
		System.out.println(b);// 15 Calling static variable directly in the same class predefined rule
		c();// 150 Calling static method directly in the same class predefined rule
		// Non static member calling
		Variable9 v9 = new Variable9();
		System.out.println(v9.a);// 10 Calling non static variable using class ref predefined rule
		v9.e();// 11 Calling non static method using class ref predefined rule

	}

}
