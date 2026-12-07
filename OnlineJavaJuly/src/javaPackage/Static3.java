package javaPackage;

import java.util.Scanner;

public class Static3 {
	int roll;//Global Variable
	String name;//Global Variable
	static String college="Annamalai University";//Static Variable
	//Non Static method
	public void getResult(int r, String n)
	{
		roll=r;
		name=n;
		System.out.println(roll+ " "+name+ " " +college);
	}
	public static void main(String[] args) {
		Static3 st3=new Static3();
		st3.getResult(123, "dhaya");
		st3.getResult(124, "selva");
		st3.getResult(125, "Ram");
		


	}

}
