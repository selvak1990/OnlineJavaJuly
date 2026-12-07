package javaPackage;
public class Inheritance4 extends Inheritance3{
	public void multiply(int x,int y)
	{
		z=x*y;
		System.out.println(z);
	}
	
	public static void main(String[] args) {
		Inheritance4 i4=new Inheritance4();
		int x=10,y=10;
		i4.add(x, y);//20
		i4.substract(20, 10);//10
		i4.multiply(10, 10);//100
		
	}

}
