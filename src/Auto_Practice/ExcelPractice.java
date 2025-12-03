package Auto_Practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class ExcelPractice {

	public static void main(String[] args) throws BiffException, IOException {
		// TODO Auto-generated method stub

		FileInputStream fs=new FileInputStream("C:\\Users\\Practice.xls");
		
		Workbook wb= Workbook.getWorkbook(fs);
		
		Sheet s= wb.getSheet("Sheet1");
		
		//System.setProperty("webdriver.chrome.driver", "E:\\jars\\chromedriver-win64\\chromedriver.exe");
		//WebDriver driver = new ChromeDriver();
		//driver.get("https://www.facebook.com/reg/");
		//driver.manage().window().maximize();
		
		int rn=s.getRows();
		int cn=s.getColumns();
		
		for(int i=0;i<rn;i++) {
			for(int j=0;j<cn;j++) {
				System.out.print(s.getCell(j, i).getContents()+" ");
			}
			System.out.println();
			
		}
	}

}
