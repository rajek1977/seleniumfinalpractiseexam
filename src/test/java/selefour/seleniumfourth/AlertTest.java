package selefour.seleniumfourth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlertTest {
	
	@Test
	public void testalert() throws InterruptedException
	{
		
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		
	    WebDriver driver= new ChromeDriver();
	    
	    driver.get("https://demoqa.com/alerts");
	    
	    driver.manage().window().maximize();
	    
	    driver.findElement(By.xpath("//button[@id='alertButton']")).click();
	    
	    Thread.sleep(4000);
	    
	    driver.switchTo().alert().accept();
	    
	    
	    driver.get("file:///C:/Rajesh/Trainings/GrotechMinds/Selenium%20Java/learningHTML1.html");
	    
	    Thread.sleep(4000);
	    
	    driver.switchTo().alert().accept();
	    
	    
	}

}
