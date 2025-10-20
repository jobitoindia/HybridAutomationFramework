package selenesePractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ValidateFBForMultipleUsers {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
	}
	
	@Test(dataProvider = "usersData", priority = 1, expectedExceptions = NullPointerException.class)
	public void validatesUsere(String username, String password) {
		
		WebElement un=driver.findElement(By.xpath("//input[@id='email']"));
		un.sendKeys(username);
		
		WebElement pass=driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys(password);
		
		WebElement loginBtn=driver.findElement(By.xpath("//input[@name='login']"));
		loginBtn.click();
	}
	
	@AfterMethod
	public void closingOperations() throws InterruptedException {
		Thread.sleep(3000);
		driver.close();
		
	}
	
	@DataProvider(name="usersData")
	public Object[][] fbUsersdata(){
		return new Object[][] {
			{"rushi","pass@123"},
			{"abhi","pass@123"},
			{"balaji","balaji@123"}
			
		};}
}
