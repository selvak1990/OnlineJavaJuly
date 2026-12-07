package javaPackage;

import java.util.HashMap;
import java.util.Hashtable;

public class HashMapVsHashTable {

	public static void main(String[] args) {
		//HashMap
		HashMap <Integer,String>hm=new HashMap<Integer,String>();
		hm.put(1, "jan");
		hm.put(2, "feb");
		hm.put(3, "mar");
	
		System.out.println(hm);
		System.out.println(hm.get(1));
		System.out.println(hm.get(2));
		System.out.println(hm.get(3));
		
		//HashTable
		Hashtable <Integer,String>ht=new Hashtable<Integer,String>();
		ht.put(1, "jan");
		ht.put(2, "feb");
		ht.put(3, "mar");
		hm.put(null, null);
		System.out.println(ht);
		System.out.println(ht.get(1));
		System.out.println(ht.get(2));
		System.out.println(ht.get(3));
	}

}
