package javaPackage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

public class FileHandling2 {
	
	public static void main(String[] args) throws IOException {
        File folder = new File("C:\\Users\\selva\\Desktop\\Resume\\ram");

        boolean mkdirs = folder.mkdirs();

        System.out.println("Folder created: " + mkdirs);

        File file = new File("C:\\Users\\selva\\Desktop\\Resume\\ram\\new.txt");

        boolean newFile = file.createNewFile();

        	FileUtils.write(file, "hi Dhaya");
        	System.out.println("done");
        
        
        System.out.println("File created: " + newFile);

        FileWriter write = new FileWriter(file);

        write.write("selva");

        write.close();

        System.out.println("Data written successfully");
	}

}
