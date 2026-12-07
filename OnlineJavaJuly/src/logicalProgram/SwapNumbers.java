package logicalProgram;
public class SwapNumbers {
	public static void main(String[] args) {
			int a=-7,b=3;
			
			System.out.println("Before Swapping a="+a);
			System.out.println("Before Swapping b="+b);

			
			//swapping without third variable
			a=a+b;
			b=a-b;
			a=a-b;
			
			System.out.println("After Swapping a="+a);
			System.out.println("after Swapping b="+b);

	}

}
