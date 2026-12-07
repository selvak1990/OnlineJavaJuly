package javaPackage1;
public class Dog extends Animal {
	public Dog()
	{
		super("monkey");
	
		super.makeSound();
		System.out.println("Dog");
		System.out.println(super.age);
	}
	public static void main(String[] args) {
		Dog d1=new Dog();
	}

}
