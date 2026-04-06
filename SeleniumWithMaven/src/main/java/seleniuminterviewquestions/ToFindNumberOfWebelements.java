package seleniuminterviewquestions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ToFindNumberOfWebelements {
	public static void main(String[] args) {
WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/select-menu.php");
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		
		
		System.out.println(links.size());
	}
	
	
	

}
