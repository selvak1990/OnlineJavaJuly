package javaPackage;
//parent class
public class Animal {
	int age=12;
	
	public Animal(String name) {
		System.out.println(name);
	}
	void makeSound() {
		System.out.println("Animal make sounds");
	}
}
//child class
class Dog1 extends Animal {
	public Dog1() {
		super("monkey");
		super.makeSound();
		System.out.println("Dog");
		System.out.println(age);
	}
}
