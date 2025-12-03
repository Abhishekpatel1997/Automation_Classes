package Auto_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFilePractice {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//String url= s.getCell(1, 9);
		driver.get("https://demoqa.com/upload-download");
		driver.manage().window().maximize();
		
		WebElement upload= driver.findElement(By.xpath("//input[@id='uploadFile']"));
		String filepath="C:\\eclipse_workspace\\Abhishek_Patel_Resume.pdf";
		Thread.sleep(1000);
		upload.sendKeys(filepath);
		Thread.sleep(1000);
		driver.close();

	}

}
