package javaPackage;
public class ExceptionHandling2 {
	public static void main(String[] args) {
		String s = null;
		try {
			System.out.println(s.length());
		} catch (Exception e) {
			System.out.println("Null Pointer Exception Handled");
		}
		String s1 = "CoreJava";
		try {
			int i = Integer.parseInt(s1);
		} catch (NumberFormatException e) {
			System.out.println("Number Format Exception Handled");
		}
		int a[] = new int[5];
		try {
			a[7] = 50;
		} catch (Exception e) {
			System.out.println("Array Index OutOfBounds Exception Handled");
		}
	}
}
