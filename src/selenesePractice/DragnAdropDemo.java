package selenesePractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragnAdropDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable");
		
		Actions act=new Actions(driver);
		
		WebElement sourceElement=driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement destElement=driver.findElement(By.xpath("//div[@id='droppable']"));
		
		act.dragAndDrop(sourceElement, destElement).build().perform();


	}

}
