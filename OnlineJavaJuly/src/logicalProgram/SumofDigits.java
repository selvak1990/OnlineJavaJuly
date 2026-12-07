package logicalProgram;

import java.util.Scanner;

public class SumofDigits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
			int number=sc.nextInt();
			int count =0;
			
			while(number!=0)
			{
				int dig=number%10;
				 	count =dig+count;
				 	number=number/10;
				
			}
			System.out.println("Sum of digits : "+count);

	}

}
