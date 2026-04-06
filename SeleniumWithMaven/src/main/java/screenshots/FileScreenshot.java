package screenshots;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FileScreenshot {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://in.search.yahoo.com/search?fr=mcafee&type=E211IN714G0&p=mahesh+babu+images");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@referrerpolicy='unsafe-url'])[6]")).click();
		Thread.sleep(2000);
driver.findElement(By.xpath("//img[@src='https://tse4.mm.bing.net/th/id/OIP.chLCoZIbZUIBBc_kKz5YLAHaJO?pid=Api&P=0&h=180']")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("View image")).click();
		Thread.sleep(2000);
		
		File sourceFile = driver.getScreenshotAs(OutputType.FILE);
		File destinationFile = new File("./screenshots/mahesh.jpg");
		FileUtils.copyFile(sourceFile, destinationFile);

		

	}

}
