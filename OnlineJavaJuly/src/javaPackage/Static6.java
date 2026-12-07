package javaPackage;

public class Static6 {
	String a;//Global Variable
	int b;//Global Variable
	static int c=4;//static variable
	//static method
	public static void a()
	{
		System.out.println("Hello Static");
	}
	public static void main(String[] args) {
		Static6 st6=new Static6();
		st6.a="Core Java";
		st6.b=1;
		c=2;
		a();//Hello Static
		System.out.println(st6.a);//Core Java
		System.out.println(st6.b);//1
		System.out.println(c);
	}

}
