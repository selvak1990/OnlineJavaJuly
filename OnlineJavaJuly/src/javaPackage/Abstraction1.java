package javaPackage;
public abstract class Abstraction1 
{
		static int a=5; //Static Variable
		int b=5;			//Global Variable
		final int c=10;	//Final Variable
		
		//abstract method
		public abstract void eat();
		
		//Non abstract method
		public void a()
		{
			System.out.println("non abstarct method");
		}
}
