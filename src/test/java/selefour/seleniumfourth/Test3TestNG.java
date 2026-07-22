package selefour.seleniumfourth;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test3TestNG {
	
	@Test(groups= {"smoke"})
	public void googleTest()
	{
System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		
	    WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}


}
