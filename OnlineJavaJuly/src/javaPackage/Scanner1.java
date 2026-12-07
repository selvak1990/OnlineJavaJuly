package javaPackage;
import java.util.Scanner;
public class Scanner1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); // ctrl+shift+o
		System.out.println("Enter the Age:");
		int age = sc.nextInt();

		System.out.println("Enter the RollNo:");
		int number = sc.nextInt();

		System.out.println("Enter the name:");
		String name = sc.next();

		sc.nextLine();

		System.out.println("Enther The perement address:");
		String address = sc.nextLine();

		System.out.println(age);
		System.out.println(number);
		System.out.println(name);
		System.out.println(address);
		sc.close();
	}

}
