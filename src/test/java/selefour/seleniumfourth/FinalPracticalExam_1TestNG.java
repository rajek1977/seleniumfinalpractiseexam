package selefour.seleniumfourth;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class FinalPracticalExam_1TestNG {
	
	
	@Test
	public void productBelongstoHP() throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Laptop" + Keys.ENTER);
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()='HP']/preceding-sibling::div/descendant::i")).click();
		Thread.sleep(3000);
		
		List<WebElement> hpLaptops=driver.findElements(By.xpath("//div[@role='listitem' and @data-component-type='s-search-result']"));
		
		for(WebElement we: hpLaptops)
		{
			String laptopHeading= we.getText();
			
			Assert.assertTrue("Expected heading to contain 'HP', but found: " + laptopHeading, laptopHeading.contains("HP"));
		}
		
		
	}

}
