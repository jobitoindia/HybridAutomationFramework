package selenesePractice;

import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ToopTipDemo {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
	}
	
	@Test(dataProvider ="hi")
	public void validateUsers(String uName, String pass) throws InterruptedException {
		WebElement un=driver.findElement(By.xpath("//input[@id='email']"));
		un.sendKeys(uName);

		WebElement ps=driver.findElement(By.xpath("//input[@id='pass']"));
		ps.sendKeys(pass);
		
		WebElement lBtn=driver.findElement(By.xpath("//input[@name='login']"));
		lBtn.click();
		
	}
	
	@AfterMethod
	public void closingOperations() throws InterruptedException {
		Thread.sleep(3000);
		driver.close();
	}
	
	@DataProvider(name="hi")
	public Object[][] dataSet() {
		return new Object[][] {
			{"user1","data@123"},
			{"user2","data@123"},
			{"user3","data@123"}
		};
		
	}
	
}
