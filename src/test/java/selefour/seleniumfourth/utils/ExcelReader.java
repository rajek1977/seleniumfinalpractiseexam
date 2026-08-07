package selefour.seleniumfourth.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public  class ExcelReader {

	static Object[][] d=new Object[2][2];
	public static Object[][] readExcel() throws EncryptedDocumentException, IOException{
	FileInputStream fs=new FileInputStream("C:\\Rajesh\\spring\\workspaces\\seleniumfourthagain\\seleniumfourth\\credentials.xlsx");
    Workbook wb= WorkbookFactory.create(fs);
    for(int row=0;row<2;row++)
	{
		String uname=wb.getSheet("Sheet1").getRow(row).getCell(0).getStringCellValue();
		String pwd=wb.getSheet("Sheet1").getRow(row).getCell(1).getStringCellValue();
		d[row][0]=uname;
		d[row][1]=pwd;
		
		System.out.println(uname);
		System.out.println(pwd);
	}
    return d;
    
	}
}
