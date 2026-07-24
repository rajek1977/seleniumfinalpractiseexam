package selefour.seleniumfourth;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.FindBy;
//

public class TestsForTestNGPage {

	WebDriver driver;
	
	@FindBy(xpath="//input[@type='text']")
	WebElement searchTextBox;
	
	@FindBy(xpath="//a[text()='ResMed SD Card for S9 & S10 Devices']")
	WebElement product;
	
	@FindBy(xpath="//h1[@class='t4s-product__title']")
	WebElement productHeading;
	
	@FindBy(xpath="//button[@name='add']")
	WebElement addToCartButton;
	
	@FindBy(xpath="//input[contains(@id,'miniupdates')]")
    WebElement qty;
	
	@FindBy(xpath="(//button[@class='t4s-quantity-selector is--plus'])[2]")
	WebElement incrementQty;
	
	@FindBy(xpath="//div[@class='t4s-cart__totalPrice']")
	WebElement totalPriceDisplayed;
	
	
	public void search() throws InterruptedException {
		searchTextBox.click();
		searchTextBox.sendKeys("ResMed SD Card for S9 & S10 Devices" + Keys.ENTER);
		
		Thread.sleep(3000);
	}
	
	public void clickOnProduct() throws InterruptedException
	{
		product.click();
		Thread.sleep(3000);
	}
	
	public String validateProduct() throws InterruptedException
	{
		String productTitle=productHeading.getText();
		//Assert.assertEquals(productTitle, "ResMed SD Card for S9 & S10 Devices");
		//System.out.println("Product heading matches");
		return productTitle;
		
//		driver.findElement(By.xpath("(//button[@class='t4s-quantity-selector is--plus'])[1]")).click();
	}
	
	public void clickOnAddtoCart() throws InterruptedException
	{
		addToCartButton.click();
		Thread.sleep(10000);
	}

	public String quantityDisplayed() throws InterruptedException
	{
		String qtyDisplayed=qty.getAttribute("value");
		System.out.println("Cart quantity found is " + qtyDisplayed);
		return qtyDisplayed;
//		Thread.sleep(10000);
	}
	
	public void incrementQty() throws InterruptedException
	{
		incrementQty.click();
		Thread.sleep(5000);
	}
	
	public String validateTotalPrice() throws InterruptedException
	{
		String price=totalPriceDisplayed.getText();
		return price;
	}
	
	public TestsForTestNGPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	
}
