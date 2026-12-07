package javaPackage;
public class Encapsulation1 {
	private Object  inputData;			//	Global Variable
	final int c=2;				//final variable
	
	public void a()
	{
		//c=5; //final variable can not change the value
	}
	//final method
	final void b()
	{
		System.out.println("Hello Final Method");
	}
	public void setInputData(Object s) {
		inputData=s;
	}
	public Object getInputData() {
		return inputData;
	}
	
	
	
}
