package javaPackage;
public class Static2 {
		String name;
		static String college="Annamalai University";
	public static void main(String[] args) {
		Static2 st2=new Static2();
		st2.name="Selva";
		System.out.println(st2.name);
		System.out.println(Static2.college);
		
		Static2 st3=new Static2();
		st3.name="dhaya";
		System.out.println(st3.name);
		System.out.println(Static2.college);
		
	}

}
