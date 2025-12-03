package Auto_Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "E:\\jars\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=774088017322&hvpos=&hvnetw=g&hvrand=10111536040651235721&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007796&hvtargid=kwd-64107830&hydadcr=14452_2429115&gad_source=1");
		driver.manage().window().maximize();
		
	List<WebElement> link=driver.findElements(By.tagName("a"));
	System.out.println("Total number of link is:"+ link.size());
	
	if (!link.isEmpty()) {
        WebElement lastLink = link.get(link.size() - 1);
        System.out.println("Last link text: " + lastLink.getText());
        System.out.println("Last link is enabled: " + lastLink.isEnabled());

        
            lastLink.click();
            System.out.println("Last link clicked successfully!");
        
    } else {
        System.out.println("No links found on the page.");
    }

    driver.quit();
}
}