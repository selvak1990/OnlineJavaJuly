package javaPackage;
public class Constructor3 {
	//Constructor Overloading 
	public Constructor3() {
			System.out.println("No Parameter");
	}
	
	public Constructor3(int i) {
		System.out.println("int Parameter");
}
	
	public Constructor3(String j) {
		System.out.println("String Parameter");
}
	public static void main(String[] args) {
		Constructor3 c1=new Constructor3();				//No Parameter
		Constructor3 c2=new Constructor3("dhaya");//String Parameter
		Constructor3 c3=new Constructor3(1);			//int Parameter
	}

}
