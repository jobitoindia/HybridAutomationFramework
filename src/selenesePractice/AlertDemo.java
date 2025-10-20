package selenesePractice;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertDemo {

	public static void main(String[] args) throws InterruptedException 
	{
		
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/delete_customer.php");
		
		driver.manage().timeouts().implicitlyWait(3000, TimeUnit.MILLISECONDS); //implicitwait

		WebElement inputField=driver.findElement(By.xpath("//input[@name='cusid']"));
		inputField.sendKeys("53290");
		
		WebElement sbumutBtn=driver.findElement(By.xpath("//input[@name='submit']"));
		
		WebDriverWait wait=new WebDriverWait(driver, 3);  //explicit wait condition
		wait.until(ExpectedConditions.elementToBeClickable(sbumutBtn));   
		
		Wait<WebDriver> we=new FluentWait<WebDriver>(driver).withTimeout(5, TimeUnit.SECONDS).  //fluentwait
				pollingEvery(Duration.ofMillis(1000)).ignoring(NoSuchElementException.class);
		
		Alert alertMsg=driver.switchTo().alert();
		Thread.sleep(5000);  //hard code wait condition
//		alertMsg.accept();
//		alertMsg.dismiss();
		System.out.println(alertMsg.getText());
		driver.quit();
//		Thread.sleep(3000);
		

	}

}
