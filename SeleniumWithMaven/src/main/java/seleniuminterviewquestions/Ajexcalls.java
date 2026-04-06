package seleniuminterviewquestions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Ajexcalls {

	public static void main(String[] args) {
WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://omayo.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)");
		
		driver.findElement(By.className("dropbtn")).click();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		
		WebElement fb =	wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Facebook")));
		
		fb.click();

	}

}

/*How to handle Ajax calls in Selenium WebDriver?
(Interview Question #37)

. Web Pages make Ajax calls, to retrieve small amount of data from server without the need for
reloading the page
. Example for Ajay call
. Selenium WebDriver handles Ajay calls using Waiting mechanism
Implicit Wait Explicit Wait Fluent Wait etc.
· Practical demonstration*/
