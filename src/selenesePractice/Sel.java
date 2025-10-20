package selenesePractice;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sel {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.navigate().to("https://demoqa.com/upload-download");
		
		((JavascriptExecutor) driver).executeScript("scroll(0,400);");
		
		WebElement chooseFile = driver.findElement(By.xpath("//input[@id='uploadFile']"));

		chooseFile.sendKeys("E:\\userData.xlsx");
		
		
	}
	

}
