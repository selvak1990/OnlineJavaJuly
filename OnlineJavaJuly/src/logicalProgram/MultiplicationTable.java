package logicalProgram;
import java.util.Scanner;
public class MultiplicationTable {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Multiplication Table for: ");
			int number=sc.nextInt();
			
			for(int i=1;i<=16;i++)
			{
				
				System.out.println(i+ " * "  +number+ "="+(number*i));
			}
		
			sc.close();
	}

}
