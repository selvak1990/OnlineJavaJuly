package javaPackage;
public class Static5 {
	int x=10;//Global Variable
	static int y=5;//Static Variable
	//non static method
	public void a()
	{
		int z=5;//Local Variable
		System.out.println(z);
	}
	static int b=6;//Static variable
	//static method
	public static void b()
	{
		int a=5;//Local variable
		System.out.println(a);
	}
	public static void main(String[] args) {
		Static5 st5=new Static5();
		st5.a();//5
		b();//5
		System.out.println(st5.b);//Not an appropriate way//6
		System.out.println(b); //6 --Correct way
		System.out.println(st5.x);//10
		System.out.println(y);//5
		

	}

}
