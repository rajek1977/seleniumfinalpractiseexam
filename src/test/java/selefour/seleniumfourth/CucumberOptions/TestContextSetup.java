package selefour.seleniumfourth.CucumberOptions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import selefour.seleniumfourth.Pages.TestBase;

public class TestContextSetup {
	
	public static WebDriver driver;
	public PageObjectManager pageObjectManager;
	public TestBase testBase;

	public TestContextSetup() {
		//super();
		driver = new ChromeDriver();
		
		testBase=new TestBase();

		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		this.pageObjectManager = new PageObjectManager(testBase.WebDriverManager());
//		driver.get("https://www.guru99.com/selenium-tutorial.html");
	}
	

}
