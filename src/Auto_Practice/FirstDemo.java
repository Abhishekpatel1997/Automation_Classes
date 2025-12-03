package Auto_Practice;

import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FirstDemo {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "E:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://money.rediff.com/sectors/bse/bankex");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		File f=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Files.copy(f, new File("C:\\Users\\Hp\\Desktop\\SS\\"+ driver.getTitle()+ ".png"));
		
		List<WebElement> table= driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr/td[1]"));
		
		for(WebElement ref:table) {
			System.out.println(ref.getText());
		}
		
		
		/*driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();*/
	
		driver.close();
	
	}

}
