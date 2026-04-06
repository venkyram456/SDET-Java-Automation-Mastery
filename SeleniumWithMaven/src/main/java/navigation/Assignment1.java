package navigation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		driver.navigate().to("https://www.wikipedia.org");
		Thread.sleep(2000);
		driver.findElement(By.id("js-link-box-en")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("searchInput")).sendKeys("selenium");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Search']")).click();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
	}

}
