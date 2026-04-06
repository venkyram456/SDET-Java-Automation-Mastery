package alerts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class alertwindow {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		driver.get("https://www.qaplayground.com/practice/alert");
		Thread.sleep(2000);
//		driver.findElement(By.className("btn")).click();
//		Thread.sleep(2000);
//		System.out.println(driver.switchTo().alert().getText());
//		driver.switchTo().alert().accept();
//		driver.findElement(By.xpath("//button[text()='Click Me']")).click();
//		Thread.sleep(6000);
//		System.out.println(driver.switchTo().alert().getText());
//		driver.switchTo().alert().accept();
//		driver.findElement(By.xpath("(//button[text()='Click Me'])[2]")).click();
//		Thread.sleep(2000);
//		System.out.println(driver.switchTo().alert().getText());
//		driver.switchTo().alert().accept();
//		Thread.sleep(2000);
//		System.out.println(driver.findElement(By.id("desk")).getText());
//		driver.findElement(By.xpath("(//button[text()='Click Me'])[2]")).click();
//		Thread.sleep(2000);
//		driver.switchTo().alert().dismiss();
//		Thread.sleep(2000);
//		System.out.println(driver.findElement(By.id("desk")).getText());
		driver.findElement(By.xpath("//button[text()='Prompt Alert']")).click();
		Thread.sleep(2000);
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(2000);
		driver.switchTo().alert().sendKeys("venky");
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.className("py-1")).getText());
		
		
		
		
		
		
		

	}

}
