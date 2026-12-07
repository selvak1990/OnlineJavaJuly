package javaPackage;

public class Encapuslation2 extends Encapsulation1{

	//final method can not be override
	/*
	public void b()
	{
		
	}
	*/
	public static void main(String[] args) {
		
	
	Encapuslation2 en=new Encapuslation2();
	
	en.setInputData("Selva");
		System.out.println(en.getInputData());
		
	en.setInputData(2);
	System.out.println(en.getInputData());
}
}