package selefour.seleniumfourth;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class FinalPracticalExam_3TestNG3 {
	
	
	@SuppressWarnings("deprecation")
	@Test
	public void priceSorting() throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Shoes" + Keys.ENTER);
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//button[@class='a-button-text'])[1]")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//button[@class='a-button-text']")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//button[@class='a-button-text'])[2]")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("(//button[@class='a-button-text']")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[@class='nav-cart-icon nav-sprite']")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[@class='a-icon a-icon-small-trash']")).click();
		
		Thread.sleep(3000);
		
		String wm=driver.findElement(By.xpath("//span[@class='nav-cart-icon nav-sprite']/preceding-sibling::span")).getText();
		
		Assert.assertTrue(wm.equals("1"));
		
	    //driver.findElement(By.xpath("//select[@role='combobox']")).click();
	    
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement dropdownElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@role='combobox']")));
		
		Select select=new Select(dropdownElement);
		
		select.selectByVisibleText("Price: Low to High");
		
		Thread.sleep(4000);
		
	//	List<WebElement> prices=driver.findElements(By.xpath("//span[@class='a-price-whole']"));
		
		List<WebElement> ws=driver.findElements((By.xpath("//div[@class='a-popover-inner']/ul/li")));
		
		
		
		for(WebElement price: ws)
		{
			String shoePrice= price.getText();
			
			if(shoePrice.equals("Price: Low to High"))
			{
			
			System.out.println(" " + shoePrice + " ");
			price.click();
			Thread.sleep(4000);
			
			break;
			}
			
			//Assert.assertTrue("Expected heading to contain 'HP', but found: " + laptopHeading, laptopHeading.contains("HP"));
		}
		
		List<WebElement> pricesElements=driver.findElements(By.xpath("//span[@class='a-price-whole']"));
		
		ArrayList<String> prices=new ArrayList<String>();
		for(WebElement we:pricesElements)
		{
			prices.add(we.getText());
		}
		
//		private static <T implements Comparable<? super T>> boolean isSorted(List<T> list){
//		    for (int i = 0; i < list.size()-1; i++) {
//		        if(list.get(i).compareTo(list.get(i+1))> 0){
//		            return false;
//		        }
//		    }
//		    return true;
//		}
//
//
//		boolean isSorted = isSorted(prices);
//		System.out.println(isSorted);
		
//		Collections.addAll(prices, null);
//		
	//	List<String> expectedPrices = Collections.sort(prices);	
		
		List<WebElement> expectedSortedList = pricesElements.stream()
                .sorted()
                .collect(Collectors.toList());
		
		List<String> sortedPrices= new ArrayList<String>();
		for(WebElement e:expectedSortedList)
		{
			sortedPrices.add(e.getText());
		}
//		sam.addAll(expectedSortedList);
	            

	        // 4. Assert both lists are identical
	        Assert.assertEquals(sortedPrices,prices);
	}

}
