package Auto_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentTwo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "E:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		//usecase 1
		String title=driver.getTitle();
		String url=driver.getCurrentUrl();
		if(title.length()>url.length()) {
			System.out.println("Pass: Application title length is greater than application url");
		}else {
			System.out.println("Fail: Url length is greater than application title length");
		}
		
		Thread.sleep(2000);
		//usecase 2
		driver.findElement(By.name("login")).click();
		Thread.sleep(1000);
		boolean loginbtnVisible=driver.findElement(By.id("loginbutton")).isDisplayed();
		if(loginbtnVisible==true) {
			System.out.println("Pass: Login button is display");
		}else {
			System.out.println("Fail");
		}
		
		boolean loginbtnEnabled=driver.findElement(By.id("loginbutton")).isEnabled();
		if(loginbtnEnabled==true) {
			System.out.println("Pass: Login button is enabled");
		}else {
			System.out.println("Fail");
		}
		
		//usecase 3
		 driver.findElement(By.className("_97w4")).click();
		 String titleForgetPage=driver.getTitle();
		 if(!titleForgetPage.contains("password1")) {
			 System.out.println("Pass: Title of the page is not containing password1");
		 }else {
			 System.out.println("Pass: It is containing password1");
		 }
		 
		 //usercase 4
		 boolean submitBtn=driver.findElement(By.id("did_submit")).isDisplayed();
		 if(submitBtn==true) {
			 System.out.println("Pass: Submit button is display");
		 }else {
			 System.out.println("Fail: Submit button is not display");
		 }
		 
		 boolean submitBtnEnabled=driver.findElement(By.id("did_submit")).isEnabled();
		 if(submitBtnEnabled==true) {
			 System.out.println("Pass: Submit button is Enabled");
		 }else {
			 System.out.println("Fail: Submit button is not Enabled");
		 }
		
		
		
		Thread.sleep(2000);
		
		
		driver.close();
	}

}
