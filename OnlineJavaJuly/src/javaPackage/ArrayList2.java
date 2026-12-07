package javaPackage;
import java.util.ArrayList;
public class ArrayList2 {
	public static void main(String[] args) {
//Declaration
		//ArrayList mylist =new ArrayList();
		//List mylist=new ArrayList();
		//ArrayList <String>mylist=new ArrayList<String>();
		
		ArrayList mylist =new ArrayList();
		//adding data in to arrayList
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("welcome");
		mylist.add('a');
		mylist.add(true);
		mylist.add(100);
		mylist.add(null);
		mylist.add(null);
		mylist.add(100);
		//printing the ArrayList
		System.out.println(mylist);
		//size of ArrayList
		System.out.println("size of an arrayList: "+mylist.size());
		//remove element from ArrayList
		mylist.remove(5);
		System.out.println("after removing: "+mylist);
		//insert element in the ArraList
		mylist.add(5,"java");
		System.out.println("After Insertion"+mylist );
		//Modify element in arraylist (Modify /replace/change)
		mylist.set(5,"Python");
		System.out.println("After Replacing"+mylist);
		//Access specific element from ArraList 
		System.out.println(mylist.get(5));
		//reading all the elements from ArrayList
		//using for loop
		for(int i=0;i<mylist.size();i++)
		{
			System.out.println(mylist.get(i));
		}
		//Enhanced for loop
		for (Object ob : mylist) 
		{
			System.out.println(ob);
		}
		//Checking arrayList is empty or not
		System.out.println(mylist.isEmpty());
		
		ArrayList mylist2=new ArrayList();
		mylist2.add(100);
		mylist2.add("welcome");
		System.out.println(mylist2);
		
		mylist.removeAll(mylist2);
		System.out.println("After removing multiple elements:"+mylist);
		
		//remove all the elements /clear
		mylist2.clear();
		System.out.println("Is arrayList empty?  "+mylist2.isEmpty());
		

		
	}

}
