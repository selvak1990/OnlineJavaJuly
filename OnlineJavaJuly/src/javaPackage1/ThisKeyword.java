package javaPackage1;

public class ThisKeyword {
	int a;
	int b, c;

	ThisKeyword(int a1, int b1, int c1) {
		a = a1;
		b = b1;
		c = c1;

	}

	void display() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}

	public static void main(String[] args) {

		ThisKeyword a1 = new ThisKeyword(3, 3, 3);
			a1.display();
	}

}
