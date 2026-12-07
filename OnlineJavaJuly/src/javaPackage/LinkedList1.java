package javaPackage;

import java.util.LinkedList;
import java.util.List;

public class LinkedList1 {

	public static void main(String[] args) {
	
		List<Integer> li=new LinkedList<Integer>();
		li.add(10);
		
		System.out.println(li);
		
		System.out.println(li.get(2));
		li.addFirst(100);
		li.addLast(20);
		System.out.println(li);

	}

}
