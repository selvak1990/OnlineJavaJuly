package logicalProgram;

import java.util.Scanner;

public class Palindrome {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num=sc.nextInt();
		
	
		int original = num;
		int rev = 0;

		while (num != 0) {
			int dig = num % 10;
			rev = rev * 10 + dig;
			num = num / 10;

		}

		if (rev == original) {
			System.out.println(original + " is a palindrome");
		} else {
			System.out.println(original + " is not a palindrome");
		}

	}

}
