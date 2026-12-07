package javaPackage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class Set1 {
	public static void main(String[] args) {
		Set s1=new HashSet();
		s1.add(100);
		s1.add(100);//Duplicate will be ignored
		s1.add("JAVA");
		s1.add(null);//Duplicate null will be ignored
		s1.add(null);
		s1.add(110.500);
		System.out.println(s1);
		//Removing Element
		s1.remove(110.5);
		System.out.println(s1);
	s1.add(24);
	System.out.println(s1);
	//Inserting Element not Possible
	//Access Specific Element -Not Possible
	List li=new ArrayList(s1);
	System.out.println(li);
	System.out.println(li.get(2));
	System.out.println(s1.size());
		for (Object object : li) {
		System.out.println(object);
	}
	}
	
	

}
