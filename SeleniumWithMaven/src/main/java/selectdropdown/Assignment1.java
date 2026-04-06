package selectdropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mdbootstrap.com/docs/standard/extended/multiselect/");
		Thread.sleep(6000);
		driver.findElement(By.className("select-arrow")).click();
		Thread.sleep(3000);
//		driver.findElement(By.xpath("(//input[@class='form-check-input'])[2]")).click();
//		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@class='form-check-input'])[3]")).click();
		
		
		
	}

}
