package xpathhhh;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class XpathwithAtrribute {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.flipkart.com/");
		
driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.xpath("(//input[@fdprocessedid='rimmu8' or @type='text'])[1]")).sendKeys("Metro women flats sandal(Orange,4)");
		driver.findElement(By.xpath("(//input[@fdprocessedid='rimmu8' or @type='text'])[1]")).submit();
		
	}

}
