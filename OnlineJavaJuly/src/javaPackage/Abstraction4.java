package javaPackage;

public class Abstraction4 extends Abstraction3{
	
	@Override
	public void deposit() {
		System.out.println("Deposit:6%");
	}
	
	public void a()
	{
		System.out.println("aMethod");
	}

	public static void main(String[] args) {
		Abstraction4 ab=new Abstraction4();
		ab.deposit();
		ab.savings();
		ab.a();
	}

	

}
