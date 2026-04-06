package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandlingFrames {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		
		driver.findElement(By.id("name")).sendKeys("Default html content");
		Thread.sleep(2000);
		driver.switchTo().frame("frm1");
		Select select = new Select(driver.findElement(By.id("course")));
		select.selectByVisibleText("Java");
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.findElement(By.id("name")).clear();
		driver.findElement(By.id("name")).sendKeys("Frame 1 work completed");
		
		driver.switchTo().frame("frm2");
		driver.findElement(By.id("firstName")).sendKeys("firstName");
		Thread.sleep(2000);
		driver.findElement(By.id("lastName")).sendKeys("R");
		
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame("frm1");
		select.selectByVisibleText("Python");
		Thread.sleep(2000);
		
		driver.switchTo().defaultContent();
		driver.findElement(By.id("name")).clear();
		driver.findElement(By.id("name")).sendKeys("Frame 2 work completed");
		
		driver.switchTo().frame("frm3");
		driver.findElement(By.id("name")).sendKeys("Frame3");
		Thread.sleep(3000);
		
		driver.switchTo().frame("frm1");
		Select select1 = new Select(driver.findElement(By.id("selectnav1")));
		select1.selectByVisibleText("- Java");
		Thread.sleep(4000);
		
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frm3");
		driver.findElement(By.id("name")).clear();
		driver.findElement(By.id("name")).sendKeys("frame3---->frame1 work completed");
		Thread.sleep(3000);
		
		driver.switchTo().frame("frm2");
		driver.findElement(By.id("femalerb")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("englishchbx")).click();
		driver.findElement(By.id("hindichbx")).click();
		Thread.sleep(3000);
		
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frm3");
		driver.findElement(By.id("name")).clear();
		driver.findElement(By.id("name")).sendKeys("Frame3--->frame2 work completed");
		Thread.sleep(3000);
		
		driver.switchTo().defaultContent();
		driver.findElement(By.id("name")).clear();
		driver.findElement(By.id("name")).sendKeys("All frames work completed");
		
		
		
		
	}

}
