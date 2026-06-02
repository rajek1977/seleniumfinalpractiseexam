package selefour.seleniumfourth.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import selefour.seleniumfourth.CucumberOptions.TestContextSetup;

public class Guru99Page {
	
	public WebDriver driver;
//	TestContextSetup testContextSetup;

	public Guru99Page(WebDriver driver) {
//		super();
		this.driver = driver;
	}
	
	By menuTab=By.xpath("//span[@class='kadence-svg-iconset']");
	
    public void user_clicks_on_the_menu_tab_on_the_guru99_page() {
    	TestContextSetup.driver.findElement(menuTab).click();
    }

}
