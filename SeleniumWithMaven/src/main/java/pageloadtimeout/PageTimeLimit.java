package pageloadtimeout;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

import org.apache.hc.core5.util.Timeout;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PageTimeLimit {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		Instant startTime = Instant.now();
		System.out.println(startTime.toString());
		driver.get("https://in.bookmyshow.com/");
		System.out.println(driver.getTitle());
		Instant endTime = Instant.now();
		System.out.println(startTime.toString());
		Duration duration = Duration.between(startTime, endTime);
		System.out.println("Duration of website "+duration.getSeconds());
		driver.quit();
		
	
	}

}
