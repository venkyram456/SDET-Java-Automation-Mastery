import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo {

	public static void main(String[] args) throws IOException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5),Duration.ofMillis(500));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("venky")));
		wait.until(d->d.findElement(By.id(null)).isDisplayed());
		
		FluentWait<WebDriver> waitt = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(5));
		
		driver.get("https://in.search.yahoo.com/search?fr=mcafee&type=E211IN714G0&p=google");
		
		

	}

}
