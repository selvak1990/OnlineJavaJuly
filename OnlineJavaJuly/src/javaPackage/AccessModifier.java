package javaPackage;
public class AccessModifier {
	private int privateAge=10;
	int defaultAge=10;
	protected int protectedAge=30;
	public int publicAge=40;
	
	public void display()
	{
		System.out.println(privateAge);
		System.out.println(defaultAge);
		System.out.println(protectedAge);
		System.out.println(publicAge);
	}
	public static void main(String[] args) {
		AccessModifier s=new AccessModifier();
			s.display();
			

	}

}
