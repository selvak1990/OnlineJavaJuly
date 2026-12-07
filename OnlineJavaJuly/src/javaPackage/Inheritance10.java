package javaPackage;

public class Inheritance10 extends Inheritance8{
	public void catMeow()
	{
		System.out.println("cat is meowing");
	}
	public static void main(String[] args) {
		Inheritance10 i=new Inheritance10();
	
		i.eat();
		i.catMeow();
		
		Inheritance9 i1=new Inheritance9();
		i1.dogPark();
		i1.eat();
		
	}
	
	
}
