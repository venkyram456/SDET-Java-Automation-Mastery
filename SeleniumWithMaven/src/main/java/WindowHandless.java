import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandless {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		String parentWindow = driver.getWindowHandle();
		driver.findElement(By.id("newWindowBtn")).click();
		Set<String> Windows = driver.getWindowHandles();
		for (String window : Windows) {
			if(!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				driver.manage().window().maximize();
				Thread.sleep(3000);
				//WebElement target_element = driver.findElement(By.id("firstName"));
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollBy(0, 1000);");
				//js.executeScript("argument.scrollIntoVeiw(true);", target_element);
				driver.findElement(By.id("firstName")).sendKeys("venky");
				Thread.sleep(3000);
				driver.close();
			}
			
		}
		driver.switchTo().window(parentWindow);
		Thread.sleep(20000);
		driver.findElement(By.id("name")).sendKeys("vikram");
	}

}
