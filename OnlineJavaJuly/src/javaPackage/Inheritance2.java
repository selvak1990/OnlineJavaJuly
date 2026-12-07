package javaPackage;
public class Inheritance2 extends Inheritance1
			//child                                  parent
{
	String name="Java";
	
	void disPlay()
	{
		System.out.println("Single Inheritance");
		System.out.println(roll);//123
		System.out.println(name);//java
	
	}
	public static void main(String[] args) {
  
		Inheritance2 i1=new Inheritance2();
		i1.disPlay();
			

	}

}
