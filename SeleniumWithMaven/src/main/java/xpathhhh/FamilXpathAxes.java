package xpathhhh;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FamilXpathAxes {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		//fallowing -sibling
		driver.findElement(By.xpath("//label[text()='Email']/following-sibling::input[@type='text']")).sendKeys("xzy@gmail.com");
		driver.findElement(By.xpath("//label[normalize-space(text())='First Name']/following-sibling::input[@maxlength=10]")).sendKeys("venky");
		
		//preceding sibling
		driver.findElement(By.xpath("//td[text()='Maria Anders']/preceding-sibling::td/child::input")).click();
		//child
		driver.findElement(By.xpath("//table[@id='contactList']/child::tbody/child::tr/child::th[text()='Contact']"));
		//parent
		driver.findElement(By.xpath("//td[text()='Giovanni Rovelli']/parent::tr/td[text()='Italy']"));
		//ancestor
		driver.findElement(By.xpath("//td[text()='Helen Bennett']/ancestor::*"));//parent and ancestor
		//ancestor or self
		driver.findElement(By.xpath("//td[text()='Helen Bennett']/ancestor-or-self::*"));//current and parent with ancestor
		//descendant
		driver.findElement(By.xpath("//table[@id='contactList']/descendant::*")); // it will show all childs
		//descendant or self
		driver.findElement(By.xpath("//table[@id='contactList']/descendant-or-self::*"));// it will current and childs
		

	}

}
