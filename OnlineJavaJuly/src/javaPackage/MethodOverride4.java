package javaPackage;
public class MethodOverride4 extends MethodOverride3
{
	public void cook()
	{
		System.out.println("Mom is cooking");
	}
	public void angry()
	{
		System.out.println("Father is angry");
	}
	public static void main(String[] args) {
		
		MethodOverride3 mo4=new MethodOverride4();
		mo4.cook();
		mo4.eat();
		mo4.handwash();
		//mo4.angry(); //Undefined because of dynamic method dispatch concept
		MethodOverride4 mo5=new MethodOverride4();
		mo5.angry();
	
	}

}
