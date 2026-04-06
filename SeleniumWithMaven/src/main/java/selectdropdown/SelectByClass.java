package selectdropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectByClass {

	public static void main(String[] args) {
	     WebDriverManager.chromedriver().setup();
	     WebDriver driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     
	     driver.get("https://proleed.academy/exercises/selenium/automation-practice-form-with-radio-button-check-boxes-and-drop-down.php");
	     
//	     WebElement bb = driver.findElement(By.className("form-select"));
//	     Select sc = new Select(bb);
//	     List<WebElement> list = sc.getOptions();
//	     for (WebElement webElement : list) {
//	    	 System.out.println(webElement.getText());
//	    	 
//	    	 JavascriptExecutor js = (JavascriptExecutor) driver;
//	    	 js.executeScript("arguments[0].style.display='block';", bb);
//			
//		}
	     WebElement wb  = driver.findElement(By.id("prefix"));
	     Select sc = new Select(wb);
	     List<WebElement> list = sc.getOptions();
	     sc.selectByVisibleText("Mr.");
	}

}
