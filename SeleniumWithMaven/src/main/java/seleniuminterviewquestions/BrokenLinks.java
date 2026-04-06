package seleniuminterviewquestions;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokenLinks {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/select-menu.php");
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		for(WebElement link : links) {
			String url = link.getAttribute("href");
			System.out.println(url);
			if(url==null || url.isEmpty()) {
				System.out.println("link is empty");
				continue;
			}
			
			try {
				HttpURLConnection http = 	(HttpURLConnection)new URL(url).openConnection();
				http.connect();
				if(http.getResponseCode()>=400) {
					System.out.println(url+ " is broken");
				}
				else {
					System.out.println(url+ " is valid");
				}
			} catch (MalformedURLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
