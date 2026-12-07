package javaPackage;
public class Array3 {
	public static void main(String[] args) {
		//Defining Multi Dimensional Array
		int [][]a= {{1,2,3},{2,2,3},{3,5,4}};
		//Total Number of rows 
	   int row = a.length;
		System.out.println(row);
		
		for(int i=0;i<row;i++)
		{
			System.out.println(a[i].length);
		}
		System.out.println("*********************");
		//outer loop
		for(int i=0;i<row;i++)
		{
			//Inner Loop
			for(int j=0;j<a[i].length;j++)
			{
				System.out.println(a[i][j]  +  " ");
			}
			System.out.println();
			
		}
		
		
		
		

	}

}
