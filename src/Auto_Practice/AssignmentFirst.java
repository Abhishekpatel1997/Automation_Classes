package Auto_Practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class AssignmentFirst {

	public static void main(String[] args) throws InterruptedException, IOException, BiffException {
		// TODO Auto-generated method stub

        FileInputStream fs=new FileInputStream("C:\\eclipse_workspace\\Copy of Practice.xls");
		
		Workbook wb= Workbook.getWorkbook(fs);
		
		Sheet s= wb.getSheet("Sheet1");
		
		System.setProperty("webdriver.chrome.driver", "E:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//String url= s.getCell(1, 9);
		driver.get(s.getCell(1, 9).getContents());
		driver.manage().window().maximize();
		
		File f=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Files.copy(f, new File("C:\\Users\\Hp\\Desktop\\SS\\"+ driver.getTitle()+ ".png"));
		
		driver.findElement(By.name("firstname")).sendKeys("AbhishekQA");
		driver.findElement(By.name("lastname")).sendKeys("Patel");
		
		Thread.sleep(2000);
		
		driver.findElement(By.name("reg_email__")).sendKeys("Abhi123@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("password_step_input")).sendKeys("Blacklistrer");
		
		driver.findElement(By.id("day")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("option[value='18']")).click();
		driver.findElement(By.id("month")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("option[value='10']")).click();
		driver.findElement(By.id("year")).click();
		driver.findElement(By.cssSelector("option[value='1997']")).click();
		Thread.sleep(2000);
		//driver.findElement(By.id("sex")).click();
		driver.findElement(By.cssSelector("input[value='2']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.name("websubmit")).click();
		
		
		
		
		
		
		Thread.sleep(2000);
		//driver.close();
	}

}
