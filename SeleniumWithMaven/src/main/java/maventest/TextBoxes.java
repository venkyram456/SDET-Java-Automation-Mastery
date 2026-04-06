package maventest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TextBoxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		
		WebElement fullname = driver.findElement(By.id("fullname"));
		if(fullname.isDisplayed()) {
			if(fullname.isEnabled()) {
				fullname.sendKeys("Venky");
				System.out.println(fullname.getAttribute("value"));
			}
		}
		
		Thread.sleep(3000);
		fullname.clear();
		WebElement email = driver.findElement(By.id("email"));
		if(email.isDisplayed()) {
			if(email.isEnabled()) {
				email.sendKeys("venkyrvsr@gmail.com");
				System.out.println(email.getAttribute("value"));
			}
		}
		
		Thread.sleep(3000);
		email.clear();
		WebElement address = driver.findElement(By.id("address"));
		if(address.isDisplayed()) {
			if(address.isEnabled()) {
				address.sendKeys("Bangalore");
				System.out.println(address.getAttribute("value"));
			}
		}
		
		Thread.sleep(3000);
		address.clear();
		WebElement password = driver.findElement(By.id("password"));
		if(password.isDisplayed()) {
			if(password.isEnabled()) {
				password.sendKeys("Venky7676@");
				System.out.println(password.getAttribute("value"));
			}
		}
		password.clear();
		
	}

}
