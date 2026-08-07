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

public class Test6TestNG {

	@DataProvider()
	public Object inputs() throws EncryptedDocumentException, IOException
	{
		
		FileInputStream fs=new FileInputStream("C:\\Rajesh\\spring\\workspaces\\seleniumfourthagain\\seleniumfourth\\credentials.xlsx");
        Workbook wb= WorkbookFactory.create(fs);
		
		Object[][] d=new Object[2][2];
		for(int row=0;row<2;row++)
		{
			String uname=wb.getSheet("Sheet1").getRow(row).getCell(0).getStringCellValue();
			String pwd=wb.getSheet("Sheet1").getRow(row).getCell(1).getStringCellValue();
			d[row][0]=uname;
			d[row][1]=pwd;
			
			System.out.println(uname);
			System.out.println(pwd);
		}
//		d[0][0]="rajanand1977@gmail.com";
//		d[0][1]="Rambo@07";
//		d[1][0]="rajanand1977@rediffmail.com";
//		d[1][1]="Rambo@07";
//		d[3][0]="Televisions";
//		d[4][0]="Cars";
//		
		return d;
		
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
