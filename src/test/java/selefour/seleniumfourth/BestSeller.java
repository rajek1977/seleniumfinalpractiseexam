package selefour.seleniumfourth;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BestSeller {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		
	    WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		
		
		Thread.sleep(3000);
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//span[@role='button' and @class='b3wTlE']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).click();
		
		driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys("Samsung mobiles" + Keys.chord(Keys.ENTER));
		
		Thread.sleep(7000);
		
		List<WebElement> mobiles= driver.findElements(By.xpath("//div[contains(@class,'col-12-12')]/descendant::a[@target='_blank']"));
		
		Thread.sleep(7000);
	    
	    //frame example below
		
//		driver.get("https://grotechminds.com/");
//		
//		driver.manage().window().maximize();
//		
//		Thread.sleep(5000);
//		
//		driver.findElement(By.xpath("//div[@id='chat-bot-launcher-button']")).click();
//		
//		Thread.sleep(2000);
//		
//		
//		WebElement iframe1= driver.findElement(By.xpath("//iframe[@id='chat-bot-iframe']"));
//		driver.switchTo().frame(iframe1);
//		
//		Thread.sleep(2000);
//		
//		driver.findElement(By.xpath("//textarea[@id='textInput']")).sendKeys("Rahul");
//		
//		driver.switchTo().defaultContent();
//		
//		Thread.sleep(2000);
//		
//		driver.findElement(By.xpath("//button[@type='button']")).click();
		
        ////iframe[@id="chat-bot-iframe"]		
		for(WebElement we:mobiles)
		{
			if(we.getText().contains("Bestseller"))
			{
				Thread.sleep(3000);
				System.out.println("Best seller text found");
				
//				we.getText().contains("Bestseller")
				we.click();
				Thread.sleep(3000);
			}
		}
		////div[contains(@class,"train-heading")]
		//driver.
		
	//	(//div[@class="QSCKDh dLgFEE"]/descendant::div)[2]/parent::div/following-sibling::div/descendant::a/div/div[text()="Bestseller"]

	}

}
