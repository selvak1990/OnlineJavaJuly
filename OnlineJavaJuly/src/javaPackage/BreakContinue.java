package javaPackage;
public class BreakContinue {
	public static void main(String[] args) {
		int i=1,j=1;
		for (i=1;i<=5;i++)
		{
			if(i==2)
			{
				continue;
			}
			System.out.println(i);
		}
		System.out.println("***********************");
		
		for(j=1;j<=5;j++)
		{
			if(j==3)
			{
				break;
			}
			System.out.println(j);
		}
			}
}
