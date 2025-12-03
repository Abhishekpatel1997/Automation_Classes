package Auto_Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentFive {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "E:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://web-locators-static-site-qa.vercel.app/Web%20Table");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement table1=driver.findElement(By.xpath("//table[@class='MuiTable-root css-1owb465']"));
		List<WebElement> coloumn=table1.findElements(By.tagName("th"));
		System.out.println("Number of coloumn :"+ coloumn.size());
		
		Thread.sleep(2000);
		WebElement staticTable=driver.findElement(By.xpath("//span[text()='Static Table - Subject Topper']"));
		staticTable.click();
		
		System.out.println("Name of all the headers :");
		Thread.sleep(2000);
		WebElement table2=driver.findElement(By.xpath("//div[@class='Table_section2']"));
		List<WebElement> header=table2.findElements(By.tagName("th"));
		for(WebElement hd:header) {
			System.out.println( hd.getText());
		}
		
		System.out.println("subject name from column 2 :");
		List<WebElement> column2=table2.findElements(By.xpath("//div[@class='Table_section2']//tr//td[2]"));
		for(WebElement hd2:column2) {
			System.out.println(hd2.getText());
		}
		
		
		
		driver.close();
	}

}
