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
import selefour.seleniumfourth.Pages.RediffPage;
import selefour.seleniumfourth.Pages.TestBase;

public class myRediffPageStepDefinition {

	TestContextSetup testContextSetup;
	public static WebDriver driver;
	PageObjectManager pageObjectManager;
	RediffPage rediffPage;
	public TestBase testBase;
	public myRediffPageStepDefinition(TestContextSetup testContextSetup) {
		//super();
		this.testContextSetup = testContextSetup;
	}

	
	
	
//	By newsTab=By.xpath("//a[@href='https://www.rediff.com/news']");)
	
	@Given("user navigates to Rediff web page")
	public void user_navigates_to_rediff_web_page() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
//	testContextSetup.driver = new ChromeDriver();

//			System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
	
	testContextSetup.testBase.driver.get("https://www.amazon.in/");
	Thread.sleep(10000);
	WebElement we1=driver.findElement(By.id("//div[@id='nav-link-groceries']"));
	Actions action=new Actions(testContextSetup.testBase.driver);
	action.moveToElement(we1).perform();
	
//	        rediffPage= testContextSetup.pageObjectManager.getRediffPage(testContextSetup.testBase.WebDriverManager());
//	        
//	        rediffPage.user_clicks_on_the_news_tab_on_the_rediff_page();
	       

//			testContextSetup.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
//
//			testContextSetup.driver.get("https://www.rediff.com/");
			
			screenshot(testContextSetup.driver, System.currentTimeMillis());
	}

	
	

	@Then("user clicks on the News tab on the rediff page")
	public void user_clicks_on_the_news_tab_on_the_rediff_page() {
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
		RediffPage rediffPage=new RediffPage(testContextSetup.driver);
		rediffPage.user_clicks_on_the_news_tab_on_the_rediff_page();
		
//		WebElement wnews=testContextSetup.driver.findElement(By.xpath("//a[@href='https://www.rediff.com/news']"));
//		wnews.click();
		screenshot(testContextSetup.driver, System.currentTimeMillis());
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
