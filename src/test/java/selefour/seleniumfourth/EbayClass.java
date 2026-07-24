package selefour.seleniumfourth;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class EbayClass {

	
	@Test
	public void eBaySearch() throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
	
    WebDriver driver= new ChromeDriver();
	
	driver.get("https://www.ebay.com/");
	
    Thread.sleep(3000);
	
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath("//input[@title='Search']")).click();
	
	driver.findElement(By.xpath("//input[@title='Search']")).sendKeys("mobiles" + Keys.ENTER);
	
	Thread.sleep(3000);
	
	driver.findElement(By.xpath("//ul/li[@data-index=0]")).click();
	
	
	}
}
