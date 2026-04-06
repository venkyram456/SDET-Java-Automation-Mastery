package screenshots;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Base64;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebdriverScreenshot {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.netflix.com/in/");
		Thread.sleep(2000);
	    TakesScreenshot take = (TakesScreenshot) driver;
		File srcFile = take.getScreenshotAs(OutputType.FILE);
		File destinationFile = new File("./screenshots/Netflix.jpg");
		FileUtils.copyFile(srcFile, destinationFile);
		Thread.sleep(2000);
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.amazon.in/?tag=msndeskabkin-21&ref=pd_sl_1tmvcmz30t_e&adgrpid=1329311168025487&hvadid=83082214468070&hvnetw=o&hvqmt=e&hvbmt=be&hvdev=c&hvlocint=&hvlocphy=116072&hvtargid=kwd-83082829756950:loc-90&hydadcr=5650_2377261&mcid=6233a7c588f136ff9af0c63d9f6745bc");
		Thread.sleep(2000);
		byte[] source = take.getScreenshotAs(OutputType.BYTES);
		File dest = new File("./screenshots/amazon.jpg");
		FileOutputStream fos = new FileOutputStream(dest);
		fos.write(source);
		Thread.sleep(3000);
				
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.flipkart.com/mobiles/pr?sid=4io");
		Thread.sleep(2000);
		String bse64 = take.getScreenshotAs(OutputType.BASE64);
		byte[] srccFile = Base64.getDecoder().decode(bse64);
		File destt = new File("./screenshots/filpkart.jpg");
		FileOutputStream  fos1 = new FileOutputStream(destt);
		fos1.write(srccFile);
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
		
		

	}

}
