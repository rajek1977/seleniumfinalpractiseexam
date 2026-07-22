package selefour.seleniumfourth;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test5TestNG {

	@Test(groups= {"smoke"})
	public void guruTest()
	{
System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		
	    WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.guru99.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
}
