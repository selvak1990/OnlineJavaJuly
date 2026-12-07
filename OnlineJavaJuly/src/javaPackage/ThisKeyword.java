package javaPackage;

public class ThisKeyword {

	int a; // Class Variable
	int b;

	ThisKeyword(int a, int b) {
		this.a = a;
		this.b = b;

	}

	void display() {
		System.out.println(a);
		System.out.println(b);

	}

	public static void main(String[] args) {
		ThisKeyword t = new ThisKeyword(10, 20);
		t.display();

	}

}
