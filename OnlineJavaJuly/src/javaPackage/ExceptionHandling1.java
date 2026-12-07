package javaPackage;

public class ExceptionHandling1 {
	public static void main(String[] args) {
		try {
			int a = 5 / 0;
		} catch (ArithmeticException e) {
			e.printStackTrace(); // print complete Exception info
			System.out.println(e);// print only Exception info
			System.out.println("Exceptuion");
		} catch (NullPointerException b) {
			System.out.println(b);
		}
		catch (ArrayIndexOutOfBoundsException c) {
			System.out.println(c);
		}
		catch (Exception d) {
			System.out.println(d);
			System.out.println("Exception Handled");
		}

	}

}
