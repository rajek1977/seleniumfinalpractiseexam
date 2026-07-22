package selefour.seleniumfourth;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test2TestNG {

	@DataProvider()
	public Object inputs()
	{
		
		Object[][] d=new Object[5][1];
		
		d[0][0]="Shoes";
		d[1][0]="Mobiles";
		d[2][0]="Laptops";
		d[3][0]="Televisions";
		d[4][0]="Cars";
		
		return d;
		
	}
	
	@Test(groups= "regression",dataProvider="inputs")
	public void amazonSearch(String searchText)
	{
		
System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		
	    WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).click();
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys(searchText + Keys.ENTER);
		
		
	}
}
