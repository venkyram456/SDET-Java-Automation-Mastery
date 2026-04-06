package mouseactionss;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseoverOrMoveEleement {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Actions action = new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
//		driver.findElement(By.name("username")).sendKeys("Admin");
//		driver.findElement(By.name("password")).sendKeys("admin123");
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//		Thread.sleep(2000);
//		action.moveToElement(driver.findElement(By.xpath("//span[.='Admin']"))).click().perform();
//		Thread.sleep(2000);
//		action.moveToElement(driver.findElement(By.xpath("//span[.='User Management ']"))).click().perform();
//		Thread.sleep(2000);
//		action.moveToElement(driver.findElement(By.xpath("//a[.='Users']"))).click().perform();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//label[.='Username']/following::div/input)[1]")).sendKeys("venky");
//		action.doubleClick(driver.findElement(By.xpath("(//label[.='Username']/following::div/input)[1]"))).perform();
		Thread.sleep(2000);
		action.contextClick(driver.findElement(By.xpath("//span[.='right click me']"))).perform();
		Thread.sleep(2000);
		action.moveToElement(driver.findElement(By.xpath("//span[.='Edit']"))).click().perform();
		Thread.sleep(2000);
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText());
		alert.accept();
		
		

	}

}
