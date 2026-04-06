package seleniuminterviewquestions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JavascrrriptExectttor {

	public static void main(String[] args) {
WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/select-menu.php");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300)");
driver.quit();
	}

}

/*What is JavascriptExecutor and in which case
JavascriptExecutor will help in Selenium
automation? (Interview Question #36)
. JavascriptExecutor is a predefined interface in Selenium WebDriver API
. Using JavascriptExecutor, we can run JavaScript code in Selenium.
Practical Demonstration
. We generally use JavascriptExecutor in Selenium WebDriver,
When the normal click() is not workingSelenium WebDriver don't have the capability to scroll the
pageAnd many more cases, where Selenium WebDriver's default things are not going to help*/
