package selenesePractice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileOperations {
	
	public void readData() throws IOException 
	{
		FileInputStream fis=new FileInputStream("E:\\TEST.TXT");
		int i=0;
		while((i=fis.read())!=-1) {
			System.out.print((char)i);
		}
	}

	public void writeData() throws IOException 
	{
		FileOutputStream fos=new FileOutputStream("E:\\TESTING.TXT");
		String str="Welcome to JOBITO";
		byte[] data=str.getBytes();
		fos.write(data);
		fos.close();	
	}
	
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileOperations fo=new FileOperations();
		fo.readData();
		fo.writeData();
	}
}
