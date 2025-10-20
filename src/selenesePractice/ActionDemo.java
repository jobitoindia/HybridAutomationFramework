package selenesePractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/buttons");
		Actions act=new Actions(driver);
		
		WebElement doubleClickBtn=driver.findElement(By.xpath("//button[@id='doubleClickBtn']"));
		((JavascriptExecutor) driver).executeScript("scroll(0,400);");
		
		act.moveToElement(doubleClickBtn).doubleClick().build().perform();
//		act.doubleClick(doubleClickBtn).perform();
		Thread.sleep(2000);
		WebElement rightClickBtn=driver.findElement(By.xpath("//button[@id='rightClickBtn']"));
//		act.contextClick(rightClickBtn).perform();
		act.moveToElement(rightClickBtn).contextClick().build().perform();
		Thread.sleep(2000);
		WebElement normallClick=driver.findElement(By.xpath("//button[text()='Click Me']"));
		normallClick.click();
		
		

	}

}
