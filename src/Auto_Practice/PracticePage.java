package Auto_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticePage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "E:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//String url= s.getCell(1, 9);
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		
		WebElement firstName=driver.findElement(By.xpath("//input[@id='firstName']"));
		firstName.sendKeys("Abhi");
		WebElement lastName=driver.findElement(By.xpath("//input[@id='lastName']"));
		lastName.sendKeys("Patel");
		WebElement userEmail=driver.findElement(By.xpath("//input[@id='userEmail']"));
		userEmail.sendKeys("pabhi1288@gmail.com");
		WebElement gender=driver.findElement(By.xpath("//label[text()='Male']"));
		//gender.click();
		WebElement userNumber=driver.findElement(By.xpath("//input[@id='userNumber']"));
		userNumber.sendKeys("9893873440");
		WebElement dateOfBirth=driver.findElement(By.xpath("//input[@id='dateOfBirthInput']"));
		
		WebElement monthpicker=driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"));
		Select s=new Select(monthpicker);
		s.selectByVisibleText("October");
		
		Thread.sleep(1000);
		WebElement yearpicker=driver.findElement(By.xpath("//select[@class='react-datepicker__year-select"));
		Select s1=new Select(yearpicker);
		s.selectByVisibleText("1997");
		
		Thread.sleep(1000);
		WebElement datePicker=driver.findElement(By.xpath("//div[text()='18']"));
		datePicker.click();
		
		WebElement upload=driver.findElement(By.xpath("//input[@type='file']"));
		String filepath="C:\\\\eclipse_workspace\\\\Abhishek_Patel_Resume.pdf";
		upload.sendKeys(filepath);
		
		WebElement city=driver.findElement(By.xpath("//div[text()='Select State']"));
		city.click();
		
		Thread.sleep(1000);
		
		WebElement selectCity=driver.findElement(By.xpath("//div[text()='NCR']"));
		selectCity.click();
		
		Thread.sleep(1000);
		WebElement state=driver.findElement(By.xpath("//div[text()='Select City']"));
		city.click();
		WebElement selectState=driver.findElement(By.xpath("//div[text()='Delhi']"));
		selectState.click();
		
		WebElement submitBtn=driver.findElement(By.xpath("//button[@id='submit']"));
		submitBtn.click();
		
		driver.close();
		
		
	}

}
