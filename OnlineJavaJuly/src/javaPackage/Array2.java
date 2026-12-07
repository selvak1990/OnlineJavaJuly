package javaPackage;
public class Array2 {
	public static void main(String[] args) {
			//we can write array an array in below fashion as well
			int b[]= {10,20,30,40,50};
			String s[]= {"Hi","Selva","Kumar","Dhaya"};
			Object a[]= {1,2,3,"Selva",3.5,'m'};
			
			System.out.println(b.length);//5
			System.out.println(s.length);//4
			System.out.println(a.length);//6
			System.out.println(s[1]);//Selva
			System.out.println(a[5]);//m
			a[3]="Ram";
			System.out.println(a[3]);
	}

}
