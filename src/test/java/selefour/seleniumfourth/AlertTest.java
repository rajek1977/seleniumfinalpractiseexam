package selefour.seleniumfourth;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlertTest {
	
	@SuppressWarnings("unlikely-arg-type")
	@Test
	public void testalert() throws InterruptedException
	{
		
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		
	    WebDriver driver= new ChromeDriver();
	    
	    driver.get("https://demoqa.com/alerts");
	    
	    driver.manage().window().maximize();
	    
	    driver.findElement(By.xpath("//button[@id='alertButton']")).click();
	    
	    Thread.sleep(4000);
	    
	    driver.switchTo().alert().accept();
	    
	    
	    driver.get("file:///C:/Rajesh/Trainings/GrotechMinds/Selenium%20Java/learningHTML1.html");
	    
	    Thread.sleep(4000);
	    
	    driver.switchTo().alert().accept();
	    
	    
	    String[] str1= {"India","US","UK","Europe"};
	    for(int i=0;i<str1.length-1;i++)
	    {
	    	if(str1[i].equals("US")){
	    		System.out.println("Index of US is " + i);
	    	}
	    }
	    
	    ArrayList<String> al=new ArrayList<String>();
	    
	    al.add("New Delhi");
	    al.add("London");
	    al.add("New York");
	    al.add("Paris");
	    al.add("Mumbai");
	    
	    System.out.println(al.indexOf("New York"));
	    System.out.println(al.get(al.indexOf("New York")+2));
	    
	    
	}

}
