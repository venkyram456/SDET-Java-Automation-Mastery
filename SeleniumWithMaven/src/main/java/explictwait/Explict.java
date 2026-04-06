package explictwait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Explict {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		FluentWait<WebDriver> flu = new FluentWait<WebDriver>(driver);
		flu.withTimeout(Duration.ofSeconds(10));
		
		driver.get("https://www.tricentis.com/");
		driver.findElement(By.linkText("Contact")).click();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("FirstName")));//visiblityOfElementLocated
		wait.until(d->d.findElement(By.id("FirstName")).isDisplayed());
		driver.findElement(By.id("FirstName")).sendKeys("venky");
	}

}
