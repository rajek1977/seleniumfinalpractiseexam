package selefour.seleniumfourth.stepdifinitions;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import selefour.seleniumfourth.CucumberOptions.PageObjectManager;
import selefour.seleniumfourth.CucumberOptions.TestContextSetup;
import selefour.seleniumfourth.Pages.Guru99Page;
import selefour.seleniumfourth.Pages.TestBase;

public class myStepDefinition {
	
	public WebDriver driver;
	
	TestContextSetup testContextSetup;
	
	PageObjectManager pageObjectManager;
	
	Guru99Page guru99Page;
	
	public TestBase testBase;
	
	public myStepDefinition(TestContextSetup testContextSetup) {
	//	super();
		this.testContextSetup = testContextSetup;
	}

	//WebDriver driver;
	
	@Given("user navigates to Guru99 web page")
	public void user_navigates_to_guru99_web_page() throws Throwable{
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
		testContextSetup.testBase.driver.get("https://www.guru99.com/selenium-tutorial.html");
		guru99Page = testContextSetup.pageObjectManager.getGuru99Page(testContextSetup.testBase.WebDriverManager());
		Thread.sleep(10000);
		
		guru99Page.user_clicks_on_the_menu_tab_on_the_guru99_page();
		
//		 testContextSetup.driver = new ChromeDriver();
//
//		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
//
//		testContextSetup.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
//
//		testContextSetup.driver.get("https://www.guru99.com/selenium-tutorial.html");
		
		screenshot(driver, System.currentTimeMillis());
	}

	@Then("user right clicks on the web page")
	public void user_right_clicks_on_the_web_page() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		
		Actions action = new Actions(testContextSetup.driver);

		WebElement we = testContextSetup.driver
				.findElement(By.xpath("//img[@src='https://www.guru99.com/images/testiny-300x250-2.png']"));
		action.contextClick(we).perform();
		
		screenshot(driver, System.currentTimeMillis());
	}
	
	public static void screenshot(WebDriver driver, long ms)
	{

	try {
	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);
	    FileUtils.copyFile(source, new File("./ScreenShots/"+ms+"Facebook.png"));
	    System.out.println("ScreenShot Taken");
	} 
	catch (Exception e) 
	{
	    System.out.println("Exception while taking ScreenShot "+e.getMessage());
	}


	}


}
