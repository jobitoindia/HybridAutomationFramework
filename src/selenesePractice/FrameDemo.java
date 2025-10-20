package selenesePractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "E:\\softwares\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/guru99home/");
		
//		driver.switchTo().frame("a077aa5e");  //id-name
//		driver.switchTo().frame(1);    //index
		WebElement myFrame=driver.findElement(By.xpath("//iframe[@id='a077aa5e']"));
		driver.switchTo().frame(myFrame);   //webElement
		
		WebElement bannerImage=driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));
		bannerImage.click();
		
		driver.switchTo().defaultContent();  //it switch back  to main page
		
		Thread.sleep(3000);
		driver.quit();
		
		

	}

}
