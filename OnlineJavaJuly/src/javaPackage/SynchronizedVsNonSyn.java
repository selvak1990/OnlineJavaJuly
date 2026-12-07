package javaPackage;

public class SynchronizedVsNonSyn {
	
	public void run()
	{
		System.out.println("Task is running");
	}

	public static void main(String[] args) {
		SynchronizedVsNonSyn thread1=new SynchronizedVsNonSyn();
		thread1.run();
		
		SynchronizedVsNonSyn thread2=new SynchronizedVsNonSyn();
		thread2.run();
	}

}
