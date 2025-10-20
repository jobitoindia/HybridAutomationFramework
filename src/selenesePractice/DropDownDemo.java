package selenesePractice;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;

public class DropDownDemo {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub	
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		
		List<WebElement> linksCount=driver.findElements(By.xpath("//a"));
		int linkCountOnRegPage=linksCount.size();
		
		driver.get("https://demo.guru99.com/test/newtours/login.php");
		List<WebElement> linksCountonLogin=driver.findElements(By.xpath("//a"));
		int linkCountOnLoginPage=linksCountonLogin.size();
		
		driver.get("https://demo.guru99.com/test/newtours/home.php");
		List<WebElement> linksCountonHome=driver.findElements(By.xpath("//a"));
		int linkCountOnHomePage=linksCountonHome.size();
		
		int allLinksCount=linkCountOnRegPage+linkCountOnLoginPage+linkCountOnHomePage;
		System.out.println("all links on complete web site: "+allLinksCount);
		
		List<WebElement> inputFieldCount=driver.findElements(By.xpath("//input"));
		System.out.println("Total input field present on page: "+inputFieldCount.size());
		
		List<WebElement> imagesCount=driver.findElements(By.xpath("//img"));
		System.out.println("Total images field present on page: "+imagesCount.size());
		
		
		
	}

	
}
