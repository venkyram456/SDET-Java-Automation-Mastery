package maventest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumLocators {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://github.com/login");
		highlight(driver,driver.findElement(By.id("login_field")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.name("password")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.className("SessionsAuthHeader-module__authFormHeaderTitle__NXdKC1b")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.linkText("Forgot password?")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.partialLinkText("Creat")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.xpath("//label[contains(text(),'Username or email address')]")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.tagName("h1")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.cssSelector("input[type='submit']")));
		Thread.sleep(3000);
		
	}
	
	public static void highlight(WebDriver driver, WebElement element) {
	    try {
	        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
	        // Highlighting the element
	        jsExecutor.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red; background: yellow;');", element);
	    } catch (Exception e) {
	        System.out.println("Could not highlight element: " + e.getMessage());
	    }
	}

}
