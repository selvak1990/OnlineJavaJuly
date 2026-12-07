package javaPackage;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class FileHandling1 {
	public static void main(String[] args) throws IOException {
		//Create a File object representing the file path
			File folder =new File ("D:\\Java_Online_July\\dhaya"); 
			
			boolean mkdir = folder.mkdir();
			System.out.println("Folder Created");
			
			File multipleFolder =new File ("D:\\Java_Online_July\\dhaya\\java\\java1"); 
			multipleFolder.mkdirs();
			System.out.println("Multiple Folder Created");
			
			boolean directory = multipleFolder.isDirectory();
			System.out.println(directory);
			
			
			File createFile =new File ("D:\\Java_Online_July\\dhaya\\java\\java1\\java.txt"); 
			createFile.createNewFile();
			System.out.println("File Created");
			
			boolean file = createFile.isFile();
			System.out.println(file);
			
			boolean canRead = createFile.canRead();
			System.out.println(canRead);
			
			boolean canWrite = createFile.canWrite();
			System.out.println(canWrite);
			
			
			//Get file Name
			System.out.println(createFile.getName());
			//Get Path
			System.out.println(folder.getPath());
			
			
			FileWriter writer=new FileWriter(createFile);
			
			writer.write("Selva");
			writer.write("\n");
			writer.write("Dhaya");
			writer.write("\nSelenium");
			writer.close();
			
			FileReader reader =new FileReader(createFile);
			
			int data;
			while((data=reader.read())!=-1)
			{
				System.out.print((char)data);
			}
	
				reader.close();
			
	}

}
