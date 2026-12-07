package javaPackage;
public class MethodOverload1 
{
	public void aMethod(int a)
	{
		System.out.println("int parameter");
	}
	public void aMethod()
	{
		System.out.println("No Parameter");
	}
	public void aMethod(int a ,String b)
	{
		System.out.println("2 parameters");
	}
	
		public static void main(String[] args) {
			MethodOverload1 mo=new MethodOverload1();
			mo.aMethod(5);
			mo.aMethod();
			mo.aMethod(5,"Selva");

	}

}
