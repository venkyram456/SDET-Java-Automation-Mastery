package seleniuminterviewquestions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ToStoreJavascriptVariable {

	public static void main(String[] args) {
 WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/select-menu.php");
		
		JavascriptExecutor jse = 	(JavascriptExecutor)driver;
		
	
		
		String title = (String)jse.executeScript("return document.title");
		
		System.out.println(title);

	}

}

/*How to read a JavaScript variable in Selenium
WebDriver? (Interview Question #35)
. String title = (String) jse.executeScript("return document.title;");
. Practical Demonstration*/
