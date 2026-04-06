package attributevalue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.Color;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetAttributeValue {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("start-maximized");
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://github.com/login");
		
//		System.out.println(driver.findElement(By.name("login")).getTagName());
		//System.out.println(driver.findElement(By.name("login")).getAttribute("name"));
//		WebElement login = driver.findElement(By.id("login_field"));
//		login.sendKeys("venky");
//		System.out.println(login.getAttribute("value"));
		
		//System.out.println(driver.findElement(By.xpath("//label[contains(text(), 'Username or email address')]")).getText());
		
		String color = driver.findElement(By.name("commit")).getCssValue("background-color");
		String humanColor = Color.fromString(color).asHex();
		System.out.println(humanColor);
		
		

	}

}
