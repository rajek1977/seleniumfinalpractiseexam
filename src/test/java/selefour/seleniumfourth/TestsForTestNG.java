package selefour.seleniumfourth;

import org.openqa.selenium.By;
import org.bouncycastle.util.*;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import selefour.seleniumfourth.CucumberOptions.TestContextSetup;

@SuppressWarnings("unused")
public class TestsForTestNG {
	
	@Test(groups= {"smoke"})
	public void medicartLogin() throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		
	    WebDriver driver= new ChromeDriver();
		
		driver.get("https://medikart.co.in/");
		
		driver.manage().window().maximize();
		
		TestsForTestNGPage tests=new TestsForTestNGPage(driver);
		
		tests.search();
		
		tests.clickOnProduct();
		
		String text1=tests.validateProduct();
		
		Assert.assertEquals(text1, "ResMed SD Card for S9 & S10 Devices");
		
		tests.clickOnAddtoCart();
		
		String quantity=tests.quantityDisplayed();
		
		Assert.assertEquals(quantity, "1");
		
		Reporter.log("Cart quantity matched");
		
		tests.incrementQty();
		
		String totPrice=tests.validateTotalPrice();
		
		Assert.assertEquals(totPrice, "Rs. 2,820.00 INR");
		
		Reporter.log("Total price validated");
		
		System.out.println("Total price correctly reflects as  " + totPrice);
		
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("ResMed SD Card for S9 & S10 Devices");
//		
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(Keys.ENTER);
//		
//		Thread.sleep(3000);
//		
//		driver.findElement(By.xpath("//a[@href='/products/resmed-sd-card-for-s9-s10-devices?_pos=1&_sid=b478c0b2c&_ss=r' and text()='ResMed SD Card for S9 & S10 Devices']")).click();
//		
//		Thread.sleep(3000);
//		
//		String productTitle= driver.findElement(By.xpath("//h1[@class='t4s-product__title']")).getText();
//		
//		Assert.assertEquals(productTitle, "ResMed SD Card for S9 & S10 Devices");
//		
//		driver.findElement(By.xpath("(//button[@class='t4s-quantity-selector is--plus'])[1]")).click();
//		
//		driver.findElement(By.xpath("//button[@name='add']")).click();
//		
//		Thread.sleep(10000);
//		
//		String cartQty=driver.findElement(By.xpath("//input[contains(@id,'miniupdates')]")).getAttribute("value");
//		
//		Assert.assertEquals(cartQty, "2");
//		
//		System.out.println("Cart quantity found is " + cartQty);
//		
//		driver.findElement(By.xpath("(//button[@class='t4s-quantity-selector is--plus'])[2]")).click();
//		
//		Thread.sleep(5000);
//		
//		String totalCost=driver.findElement(By.xpath("//div[@class='t4s-cart__totalPrice']")).getText();
//		
//		Assert.assertEquals(totalCost, "Rs. 4,230.00 INR");
//		
//		System.out.println("Total price correctly reflects as  " + totalCost);
//		
////		driver.findElement(By.xpath("//a[@href='https://medikart.co.in/checkout/']")).click();
//		
//		Thread.sleep(3000);
//	}
	}
}
