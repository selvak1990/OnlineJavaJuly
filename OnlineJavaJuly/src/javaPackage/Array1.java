package javaPackage;
public class Array1 {
	public static void main(String[] args) {
		//Declare an array
			int a[]=new int [5];
			//int b[]= {1,2,3,4,5};
			//int []c= {1,2,3};
			System.out.println(a.length);	
			for (int i : a) {
				System.out.println(i);
			}
			System.out.println("******");
			for(int j=0;j<a.length;j++)
			{
				System.out.println(a[j]);
			}
			//Assign value to array
			a[0]=65;
			a[1]=23;
			a[2]=3;
			a[3]=9;
			a[4]=99;
			System.out.println(a[4]);
			//print all array elements

			for(int i=0;i<a.length;i++)
			{
				System.out.println(a[i]);
			}
	
			
			
			

	}

}
