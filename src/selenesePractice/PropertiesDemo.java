package selenesePractice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesDemo {

	public static void main(String[] args) throws IOException 
	{
		FileInputStream fis=new FileInputStream("E:\\Java_Development\\SeleniumDemo\\commonData.properties");
	
		Properties pr=new Properties();
		pr.load(fis);
		System.out.println(pr.getProperty("url"));
		System.out.println(pr.getProperty("env"));
//		pr.setProperty("instituName", "jobito");
	}
}
