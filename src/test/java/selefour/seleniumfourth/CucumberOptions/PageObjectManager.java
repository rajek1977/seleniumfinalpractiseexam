package selefour.seleniumfourth.CucumberOptions;

import org.openqa.selenium.WebDriver;

import selefour.seleniumfourth.Pages.Guru99Page;
import selefour.seleniumfourth.Pages.RediffPage;

public class PageObjectManager {
	
	public WebDriver drivee;
	
	public RediffPage rediffPage;
	
	public Guru99Page guru99Page;
	
//	public TestContextSetup testContextSetup;

	public PageObjectManager(WebDriver driver) {
//		super();
//		this.testContextSetup = new TestContextSetup();
		this.drivee=driver;
	}
	
	public RediffPage getRediffPage(WebDriver driver) {
		rediffPage=new RediffPage(driver);
		return rediffPage;
	}
	
	public Guru99Page getGuru99Page(WebDriver driver) {
		guru99Page=new Guru99Page(driver);
		return guru99Page;
	}
	
	
	

}
