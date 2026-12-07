package javaPackage;

//Parent Class
public class SuperAnimal {
	String color = "White";

	void eat() {
		System.out.println("Eating");
	}

}

//Child Class
class Dog extends SuperAnimal {
	String color = "Black";

	void displayColor() {
		System.out.println(super.color);
	}

	void eat() {
		super.eat();
		 System.out.println("Chiken Eating");
	}

}