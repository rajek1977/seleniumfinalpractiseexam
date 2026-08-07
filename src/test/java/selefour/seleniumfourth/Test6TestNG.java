package selefour.seleniumfourth;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import selefour.seleniumfourth.utils.ExcelReader;

public class Test6TestNG {

	@DataProvider()
	public Object inputs() throws EncryptedDocumentException, IOException
	{
		
    	Object[][] d1=new Object[2][2];
    			
		d1= ExcelReader.readExcel();
		return d1;
		
	}
	
	@Test(groups= "regression",dataProvider="inputs")
	public void acmeSearch(String uname,String pwd) throws InterruptedException
	{
		
System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		
	    WebDriver driver= new ChromeDriver();
		
		driver.get("https://acme-test.uipath.com/login");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.cssSelector("input.form-control[name='email']")).sendKeys(uname);
		
		driver.findElement(By.cssSelector("input.form-control[name='password']")).sendKeys(pwd+ Keys.ENTER);
		
		Thread.sleep(4000);
		
		Reporter.log(uname + " is logged in");
	}
}
