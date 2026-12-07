package javaPackage;

import java.util.Arrays;

public class Variable5 {

	public static void main(String[] args) {
		
		int a[]= {10,20,3,4,50}; //int type array
		
		String s[]= {"selva","dhaya","ram","10","3.5"}; //String type array
		
		Object s1[]= {"selva",'c',10,5.9,9790324512l,3<4};
		
		System.out.println(a[0]);//10
		System.out.println(a[1]);//20
		System.out.println(a[2]);//3
		System.out.println(a[3]);//4
		System.out.println(a[4]);//50
		
		System.out.println("***********************");
		
		System.out.println(s[0]);//selva
		System.out.println(s[1]);//dhaya
		System.out.println(s[2]);//ram
		System.out.println(s[3]);//10
		System.out.println(s[4]);//3.5
	System.out.println("***************************");	
		System.out.println(s1[0]);//selva
		System.out.println(s1[1]);//c
		System.out.println(s1[2]);//10
		System.out.println(s1[3]);//5.9
		System.out.println(s1[4]);//9790324512
	}

}
