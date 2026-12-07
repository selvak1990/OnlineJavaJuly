package logicalProgram;

import java.util.Arrays;

public class AnagramCheck {
	public static void main(String[] args) {
			
String s1="live";
String s2="hell";
   char[] a=s1.toCharArray();
   char[] b=s2.toCharArray();
   
   		Arrays.sort(a);                      // s    i   l   e    n   t   after sorting :  e   i    l   n    s    t
   		Arrays.sort(b);
   		
   		//System.out.println(a);
   		//System.out.println(b);          //l    i    s    t     e     n  after sorting : e   i    l   n    s    t
   		
   		if(Arrays.equals(a, b))
   		{
   			System.out.println("Anagram");
   		}
   		else
   		{
   			System.out.println("Not Anagram");
   		}
	}

}
