package javaPackage;

public class Loops1 {
public static void main(String[] args) {
	//enhanced for loop
	
	Object a[]= {"Selva","Dahaya",1,2.3,9790324512l};
	int b[]= {1,2,3,4,5,6};
	for (int ram : b) 
	{
		System.out.println(ram);
	}
	System.out.println("************");
	
	for(int j=0;j<=3;j++)
	{
		System.out.println(a[j]);
	}
	System.out.println("**************");
	for (Object object : a) {
		System.out.println(object);
	}
}
}
