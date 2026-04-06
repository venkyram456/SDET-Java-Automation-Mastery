package screenshots;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Base64;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScreenshotWithBase64 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriverManager.chromedriver().setup();
		RemoteWebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.netflix.com/in/");
		Thread.sleep(2000);
		
	   String base64 = driver.getScreenshotAs(OutputType.BASE64);
	   byte[] srcFile = Base64.getDecoder().decode(base64);
	   File destinationFile = new File("./screenshots/Netflix.jpg");
	   FileOutputStream fos = new FileOutputStream(destinationFile);
	   fos.write(srcFile);
	   Thread.sleep(2000);
	   driver.quit();
		

		
		
	}

}
