package javaPackage;

public class Methodoverloading1Calculator 
{
	 public void add(int a,int b)
	 {
		 System.out.println(a+b);
	 }
	 public void add(int a,int b,int c)
	 {
		 System.out.println(a+b+c);
	 }
	 
	 public void add(double a,double b)
	 {
		 System.out.println(a+b);
	 }
	 
	 public static void main(String[] args)
	 {
	
		 Methodoverloading1Calculator mo=new Methodoverloading1Calculator();
		 mo.add(10, 12);
		 mo.add(10, 22);
		 mo.add(23.5, 45.7);
	}
}