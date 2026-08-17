package selefour.seleniumfourth;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Test7TestNG {
	
	@Test
	public void robotTest() throws AWTException
	
	{
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.toolsqa.com/");
		System.out.println(driver.getTitle());
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		Actions act= new Actions(driver);
		
		act.contextClick(driver.findElement(By.xpath("//a[@href='/selenium-training?q=headers']"))).perform();
		
		Robot rbt=new Robot();
		
		rbt.keyPress(KeyEvent.VK_DOWN);
		rbt.keyPress(KeyEvent.VK_DOWN);
		
		rbt.keyPress(KeyEvent.VK_ENTER);
				
	}
	

}
