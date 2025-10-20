package selenesePractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumDemo {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
//		driver.get("https://www.facebook.com/");
		driver.navigate().to("https://www.facebook.com/");
		
		WebElement userName,pssword;
		
//		userName=driver.findElement(By.cssSelector("input[id='email']"));
		userName=driver.findElement(By.xpath("//input[@id='email']"));  //$ is used ends-wth
		
		userName.sendKeys("8208134076");
		
		userName.sendKeys(Keys.chord(Keys.CONTROL,"A"),Keys.chord(Keys.CONTROL,"c"));
		
		pssword=driver.findElement(By.xpath("//input[@id='pass']"));
		
		pssword.sendKeys(Keys.chord(Keys.CONTROL,"v"));
		
		
		
		
		
		
		
	}

}
