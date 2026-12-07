package javaPackage;
public class UnaryOperator1 {
	public static void main(String[] args) {
		int a=5;
		System.out.println(a); //5
		System.out.println(a++);//5 (post - increment prints 5, a become 6)
		System.out.println(a);//6
		System.out.println(++a);//7 (pre - increment prints 7, a become 7)
		System.out.println(a);//7
		System.out.println(a--);// 7 (post - increment prints 7, a become 6)
		System.out.println(a);//6
		System.out.println(--a);//5 (pre - increment prints 5, a become 5)
		System.out.println(a);//5
		System.out.println(--a);//4(pre - increment prints 4, a become 4)
		System.out.println(a);
		
	}

}
