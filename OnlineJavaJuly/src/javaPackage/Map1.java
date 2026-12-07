package javaPackage;
import java.util.HashMap;
import java.util.Map;

public class Map1 {
	public static void main(String[] args) {
		Map <Integer,String>m=new HashMap <Integer,String>();
		
		m.put(1, "selva");
		m.put(2, "dhaya");
		m.put(30, "ram");
		m.put(4, "kumar");
		System.out.println(m);
		m.put(23, null);
	
		m.put(null, null);
		m.put(null, null);
	
		
		m.put(2, "ram");
		System.out.println(m);
		
		System.out.println(m.get(4));
		
		m.remove(4);
		System.out.println(m);
		
		System.out.println(m.containsKey(3));
		
		System.out.println(m.containsValue("selva"));
		System.out.println(m.size());
	}

}
