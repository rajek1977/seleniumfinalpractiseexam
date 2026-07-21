package selefour.seleniumfourth.Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestBase {

	
	public WebDriver driver;
	
	public WebDriver WebDriverManager()
	{
		if(driver==null) {
		driver = new ChromeDriver();

		System.setProperty("webdriver.chrome.driver", "C:\\Rajesh\\spring\\workspaces\\seleniumfourthagain\\seleniumfourth\\chromedriver.exe");
		
	//	driver.get("https://www.guru99.com/");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		}
		return driver;
	}
}
