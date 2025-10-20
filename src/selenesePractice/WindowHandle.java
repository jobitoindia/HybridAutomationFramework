package selenesePractice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandle {

	public static void main(String[] args) throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/popup.php");
		
		WebElement clickHereLink=driver.findElement(By.xpath("//a[@href='../articles_popup.php']"));
		String parentWindowID=driver.getWindowHandle();  //stored the default id of windows
		clickHereLink.click();
		
		Set<String> allWindowID=driver.getWindowHandles(); // stored all the IDs opned by the selenium
		
		for(String str:allWindowID) {
			
			if(!str.equals(parentWindowID)) {
				driver.switchTo().window(str);
				WebElement emailField=driver.findElement(By.xpath("//input[@name='emailid']"));
				emailField.sendKeys("jobito@gmail.com");
				WebElement submitBtn=driver.findElement(By.xpath("//input[@name='btnLogin']"));
				submitBtn.click();
			}
			
		}
		driver.switchTo().window(parentWindowID);

//		driver.close();  // closes only current windows
//		driver.quit();  // closes all the windows opened by the selenium

	}

}
