package maventest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RadioCheckButtonLink {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
		driver.findElement(By.id("firstName")).sendKeys("Venky");
		Thread.sleep(3000);
		driver.findElement(By.id("lastName")).sendKeys("R");
		Thread.sleep(3000);
		WebElement femalerb = driver.findElement(By.id("femalerb"));
		if(!femalerb.isSelected()) {
			femalerb.click();
		}
		Thread.sleep(3000);
		driver.findElement(By.id("englishchbx")).click();
		WebElement hindichbx = driver.findElement(By.id("hindichbx"));
		hindichbx.click();
		Thread.sleep(2000);
		if(hindichbx.isSelected()) {
			hindichbx.click();
		}
		driver.findElement(By.id("email")).sendKeys("venkyrvr@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("Venky7676@");
		Thread.sleep(2000);
		driver.findElement(By.id("registerbtn")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.id("msg")).getText());
		driver.findElement(By.id("clearbtn")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Click here to navigate to the home page")).click();
		
	}

}
