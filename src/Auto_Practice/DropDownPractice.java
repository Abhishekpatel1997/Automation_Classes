package Auto_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownPractice {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//String url= s.getCell(1, 9);
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		
		WebElement dropdown1=driver.findElement(By.xpath("//div[text()='Select Option']"));
		dropdown1.click();
		Thread.sleep(1000);
		WebElement option1=driver.findElement(By.xpath("//div[text()='Group 1, option 1']"));
		option1.click();
		
		
		Thread.sleep(1000);
		
	
		WebElement dropdown2=driver.findElement(By.xpath("//div[text()='Select Title']"));
		dropdown2.click();
		Thread.sleep(1000);
		WebElement option2=driver.findElement(By.xpath("//div[text()='Mr.']"));
		option2.click();
		
		
		Thread.sleep(1000);
		
		WebElement dropdown3=driver.findElement(By.id("oldSelectMenu"));
		Select s3=new Select(dropdown3);
		Boolean visible3=s3.isMultiple();
		if(visible3!=false) {
			s3.selectByVisibleText("Red");
			s3.selectByVisibleText("Blue");
			
		}else {
			s3.selectByVisibleText("Green");
		}
		
		Thread.sleep(1000);
		WebElement dropdown4=driver.findElement(By.xpath("//div[text()='Select...']"));
		dropdown4.click();
		Thread.sleep(1000);
		
		WebElement o5=driver.findElement(By.xpath("//div[text()='Blue']"));
		o5.click();
		
		
		Thread.sleep(1000);
		
		WebElement dropdown5=driver.findElement(By.xpath("//select[@id='cars']"));
		Select s5=new Select(dropdown5);
		Boolean visible5=s5.isMultiple();
		if(visible5!=false) {
			s5.selectByVisibleText("saab");
			s5.selectByVisibleText("opel");
			
		}else {
			s5.selectByVisibleText("audi");
		}
		
		driver.close();

	}

}
