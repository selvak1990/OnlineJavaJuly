package javaPackage;

public class Interface2  implements Interface1{

	@Override
	public void a() {
	System.out.println("a method");
	}

	@Override
	public void b() {
		System.out.println("b method");
	}

	@Override
	public void c() {
		System.out.println("c method");
		
	}
	public static void main(String[] args) {
		Interface2 i1=new Interface2();
		i1.a();
		i1.b();
		i1.c();
	}
	
	

}
