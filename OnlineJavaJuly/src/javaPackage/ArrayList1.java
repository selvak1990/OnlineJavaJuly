package javaPackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayList1 {

	public static void main(String[] args) {
		ArrayList<Integer> list1 = new ArrayList<Integer>();
		// Adding integer in ArrayList
		list1.add(10);
		list1.add(23);
		list1.add(3);
		list1.add(3);
		list1.addAll(Arrays.asList(34, 35, 789, 12));

		// Print ArrayList Element - 1st way
		System.out.println(list1);
		// print ArrayList Element using for Each loop
		for (Integer list2 : list1) {
			System.out.println("for each loop: " + list2);
		}

	}

}
