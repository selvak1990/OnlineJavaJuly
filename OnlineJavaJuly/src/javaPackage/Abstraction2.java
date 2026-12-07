package javaPackage;

public class Abstraction2 extends Abstraction1 {

	@Override
	public void eat() {
		System.out.println("Please Eat");

	}

	public static void main(String[] args) {
		Abstraction2 ab = new Abstraction2();
		ab.eat();
		ab.a();

	}

}
