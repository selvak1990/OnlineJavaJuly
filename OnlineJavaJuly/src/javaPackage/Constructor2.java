package javaPackage;

public class Constructor2 {
		int id;//Global Variable   or   Class variable /Instance variable
		String name;
		String address;
		
	public Constructor2() {
		System.out.println("Hello Default Constructor ");
	}
	public Constructor2(int a,String b, String c)
	{
		id=a;
		name=b;
		address=c;
	
	}
		
	//Non static method
	public void displayInfo()
	{
		System.out.println(id+ " " +name+" "+address);
	}
public static void main(String[] args) {
	//Default Constructor
	Constructor2 c1=new Constructor2();
	//parameterized constructor
	Constructor2 c2=new Constructor2(1,"dhya","chennai");
	c2.displayInfo();
	Constructor2 c3=new Constructor2(2,"selva","chidambaram");
	c3.displayInfo();
}
}
