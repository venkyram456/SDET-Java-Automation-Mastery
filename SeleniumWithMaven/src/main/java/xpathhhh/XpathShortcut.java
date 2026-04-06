package xpathhhh;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class XpathShortcut {

	public static void main(String[] args) {
		// for text we will use . (dot)
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		driver.findElement(By.xpath("//td[.='Maria Anders']"));
		driver.findElement(By.xpath("(//a[contains(.,'Sign in')])[1]"));
		driver.findElement(By.xpath("(//a[starts-with(.,'Sign in')])[1]"));
		driver.findElement(By.xpath("//label[normalize-space(.)='First Name']"));
		
		//family shortcut
		driver.findElement(By.id("//table[@id='contactList']/tbody"));// for child
		driver.findElement(By.xpath("//td[.='Maria Anders']/../../.."));// parent ,grandparent,fourparent
		driver.findElement(By.xpath("//table[@id='contactList']//*"));//descendant
		
		

	}

}
