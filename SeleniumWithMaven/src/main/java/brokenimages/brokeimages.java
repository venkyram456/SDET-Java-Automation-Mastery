package brokenimages;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document; // ఇక్కడ ఎర్రర్ వస్తోంది, ఇది యాడ్ చేయండి
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class brokeimages {

	public static void main(String[] args) throws IOException {
		brokenImageByJsoup();

	}
	
	public static void borkenImages() throws IOException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/s?k=flipkart&adgrpid=1326012633048780&hvadid=82876055231412&hvbmt=be&hvdev=c&hvlocphy=231649&hvnetw=o&hvqmt=e&hvtargid=kwd-82876681051014%3Aloc-90&hydadcr=15412_2338239&mcid=17b34daf6ece3007bf2f632e0be56074&msclkid=c7a2f8491bac16b3489b9181cfdf6a45&tag=msndeskstdin-21&ref=pd_sl_8mpp1ql5l2_e");
		
		List<WebElement> images = driver.findElements(By.tagName("img"));
		
		for(WebElement image:images) {
			String imgSrc = image.getAttribute("src");
			if(imgSrc==null || imgSrc.isEmpty()) {
				System.out.println(imgSrc+" is emty");
			}
			else {
				HttpURLConnection http = 		(HttpURLConnection)new URL(imgSrc).openConnection();
				http.connect();
				if(http.getResponseCode()>=400) {
					System.out.println(imgSrc+ " is broken");
				}
				else {
					System.out.println(imgSrc+ " is valid");
				}
			}
		}
		driver.quit();
	}
	public static void brokenImageByJsoup() throws IOException {
		Document doc = Jsoup.connect("https://www.amazon.in/...")
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Safari/537.36")
                .get();
		Elements images = doc.select("img");
		for (Element image : images) {
		     String imgSrc = image.attr("src");
		     if(imgSrc==null || imgSrc.isEmpty()) {
					System.out.println(imgSrc+" is emty");
				}
		     else {
		    	    // FIX: Handle protocol-relative URLs (starting with //)
		    	    if (imgSrc.startsWith("//")) {
		    	        imgSrc = "https:" + imgSrc;
		    	    }
		    	    
		    	    // Also handle relative paths (starting with /) if necessary
		    	    else if (imgSrc.startsWith("/")) {
		    	        imgSrc = "https://www.amazon.in" + imgSrc; 
		    	    }
		    	    try {
		    	        HttpURLConnection http = (HttpURLConnection) new URL(imgSrc).openConnection();
		    	        http.connect();
		    	        // ... rest of your validation logic
		    	    } catch (Exception e) {
		    	        System.out.println("Error connecting to: " + imgSrc);
		    	    }
		
		}
		   
	}
    
	}
}
