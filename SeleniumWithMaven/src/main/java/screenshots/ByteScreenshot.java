package screenshots;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;



import io.github.bonigarcia.wdm.WebDriverManager;

public class ByteScreenshot {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriverManager.chromedriver().setup();
		RemoteWebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.youtube.com/");
		driver.findElement(By.name("search_query")).sendKeys("pokiri telugu movie");
		Thread.sleep(2000);
		driver.findElement(By.name("search_query")).submit();
		Thread.sleep(2000);
		driver.findElement(By.className("ytCoreImageHost")).click();
		Thread.sleep(4000);
		byte[] srcFile = driver.getScreenshotAs(OutputType.BYTES);
		File destinationFile = new File("./screenshots/pokirimovie.jpg");
		FileOutputStream fos = new FileOutputStream(destinationFile);
		fos.write(srcFile);
		
		
		
	}

}
