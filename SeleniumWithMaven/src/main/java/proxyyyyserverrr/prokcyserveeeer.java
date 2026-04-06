package proxyyyyserverrr;



import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class prokcyserveeeer {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		
		Proxy proxy = new Proxy();
		proxy.setHttpProxy("myproxyaddress:8000");
		
		ChromeOptions option = new ChromeOptions();
		option.setCapability("proxy", proxy);
		
		WebDriver driver = new ChromeDriver(option);
		driver.get("https://www.google.com");
	

	}

}
