package javaPackage;
public class TypeCasting {
	public static void main(String[] args) {
			//Narrowing /Manual Casting (double to int)
		double b=5.9;
		int a=(int)b;
		System.out.println(b);//5.9
		System.out.println(a);//5
		
		//String to int conversion
		String s="10";
		int i =Integer.parseInt(s);
		System.out.println(i);//10
	

		
		//widening /Auto casting (int to double)
		int c=5;
		double d=c;//Automatic casting
		System.out.println(c);//5
		System.out.println(d);//5.0
		
		//Double to String
		String s1=String.valueOf(d);
		System.out.println("String Value: " +s1);
		System.out.println(s1);
		
		
			}

}
