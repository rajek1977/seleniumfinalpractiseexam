package selefour.seleniumfourth.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RediffPage {
	
	public WebDriver driver;
	RediffPage rediffPage;

	public RediffPage(WebDriver driver) {
//		super();
		this.driver = driver;
	}
	
	By newsTab=By.xpath("//a[@href='https://www.rediff.com/news']");
	
    public void user_clicks_on_the_news_tab_on_the_rediff_page() {
    	rediffPage.driver.findElement(newsTab).click();
    }
}
