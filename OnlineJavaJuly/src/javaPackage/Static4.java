package javaPackage;
public class Static4 {
	static int z=5;//Static Variable
	int y=1;//Global Variable
	//static method
	public static void a() 
	{
		z=10;//Modification of static variable value
		System.out.println(z);//10
	}
	//non static method
	public void b() {
		z=15;
		System.out.println(z);//15

	}
	public static void main(String[] args) {
		
		System.out.println(z);//5
		a();//10
		Static4 st4=new Static4();
		st4.b();//15
		

	}

}
