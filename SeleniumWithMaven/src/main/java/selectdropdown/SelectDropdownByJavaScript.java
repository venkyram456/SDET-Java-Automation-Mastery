package selectdropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectDropdownByJavaScript {

	public static void main(String[] args) throws InterruptedException {
		// we use this when select webelement is hidden
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://www.tutorialspoint.com/selenium/practice/select-menu.php");
		
		WebElement wb = driver.findElement(By.id("demo-multiple-select"));
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		 js.executeScript("arguments[0].style.display='block';", wb);
		 
		 Select sb = new Select(wb);
		 List<WebElement> list = sb.getOptions();
		 
		sb.selectByIndex(8);
		Thread.sleep(2000);
		sb.selectByValue("3");
		Thread.sleep(3000);
		for (WebElement webElement : list) {
			if(webElement.getText().equals("Health & Beauty")) {
				js.executeScript("arguments[0].scrollIntoView(true);", webElement);
				webElement.click();
				break;
			}
			
		}
		
		
		System.out.println(sb.getFirstSelectedOption().getText());
		

	}

}
