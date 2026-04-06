package xpathhhh;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class XpathwithFunctions {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		
		driver.findElement(By.xpath("//h1[text()='Register']")).isDisplayed();
		driver.findElement(By.xpath("//a[text()='Sign in into account']")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("(//a[contains(text(),'Sign in')])[2]")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[starts-with(text(),'Sign in into')]")).click();
		driver.navigate().back();
		driver.findElement(By.xpath("//label[normalize-space(text())='First Name']")).isDisplayed();
		driver.findElement(By.xpath("(//a[contains(text(),'Click')])[last()]")).click();
		driver.navigate().back();

	}

}
