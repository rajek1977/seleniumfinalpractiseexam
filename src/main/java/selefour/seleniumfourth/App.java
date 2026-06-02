package selefour.seleniumfourth;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

/**
 * Hello world!
 *
 */
public class App {
	@SuppressWarnings("resource")
	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("Hello World!");

		WebDriver driver = new ChromeDriver();

		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
//
//		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//		
//		WebElement we= driver.findElement(By.xpath("//select[@id='ctl00_mainContent_DropDownListCurrency']"));
//		
//		Select sel= new Select(we);
//		sel.selectByVisibleText("INR");
//		System.out.println(sel.getFirstSelectedOption().getText());
//		sel.selectByIndex(3);
//		System.out.println(sel.getFirstSelectedOption().getText());
//		driver.findElement((By.id("ctl00_mainContent_ddl_originStation1_CTXT"))).click();
//		driver.findElement((By.xpath("//a[@text='Chennai (MAA)']"))).click();
//		Thread.sleep(2000);
////		driver.findElement(null)
//		driver.findElement((By.xpath("(//a[@text='Hyderabad (HYD)'])[2]"))).click();
		
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("India");
		Thread.sleep(5000);
		
		List<WebElement> ls=driver.findElements(By.cssSelector("#div.dropdownContainer"));
		
	//	#matches//*[@id="matches"]
		
		for(WebElement we1:ls)
		{
			System.out.println(we1.getText());
		}
//
//		Actions action = new Actions(driver);
//
//		WebElement we = driver
//				.findElement(By.xpath("//img[@src='https://www.guru99.com/images/testiny-300x250-2.png']"));
//		action.contextClick(we).perform();
//
//		driver.navigate().back();
//		
//		String s1="listen";
//		String s2="silent";
//		
//		if(s1.length()!=s2.length()) {
//			System.out.println("The strings are not anagram"); 
//		}
//		else {
//			char [] d1=s1.toCharArray();
//			char [] d2=s2.toCharArray();
//			
//			Arrays.sort(d1);
//			Arrays.sort(d2);
//			System.out.println("sorted d1 " + d1.toString());
//			System.out.println("sorted d2 " + d2.toString());
//			if(Arrays.equals(d1,d2))
//			{
//				System.out.println("The strings are Anagram");
//			}
//			else
//			{
//				System.out.println("The strings are NOT  Anagram");
//			}
//			
//			
//			List<String> l1= new ArrayList<String>();
////			l1.
//			
//			ArrayList al=new ArrayList<String>();
			//al.add(0, al)
			
			File file= new File("C:\\Rajesh\\Trainings\\GrotechMinds\\Selenium Java\\Test1.xlsx");
			
			FileInputStream fis= new FileInputStream(file);
			Workbook guru99Workbook = null;
			guru99Workbook= new XSSFWorkbook(fis);
			Sheet sh1=guru99Workbook.getSheet("Sheet1");
			int rows=sh1.getLastRowNum()-sh1.getFirstRowNum();
			for(int i=0;i<rows+1;i++)
			{
				Row row= sh1.getRow(i);
//			row.getCell(0).toString()
				for(int j=0;j<row.getLastCellNum();j++)
				{
					System.out.print(row.getCell(j).getStringCellValue()+"|| ");
					if(j==1)
					{
						System.out.println();
					}
				}
			}
			
			String ss1="I Love Java";
			StringBuilder ss= new StringBuilder("I Love Java");
			System.out.println(ss.reverse().toString());
			
			String[] ls1=ss1.split(" ");
			ArrayList<String> al=new ArrayList<String>();
			for(String s:ls1)
			{
				al.add(s);
			}
		
			System.out.println(al.toString());
			Collections.reverse(al);
			System.out.print(al.toString());
	}
}
