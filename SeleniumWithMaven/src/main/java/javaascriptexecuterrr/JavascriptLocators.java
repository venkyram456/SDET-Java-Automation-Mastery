package javaascriptexecuterrr;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class JavascriptLocators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		/* By id
		 * document.getElementById('_R_64qjbjb9pb6amH1_');
		 */
		
		/* By name
		 * document.getElementsByName('email')[0];
		 */
		
		// By className
		  /*document.getElementsByClassName('x1i10hfl xggy1nq xtpw4lu x1tutvks x1s3xk63 x1s07b3s x1a2a7pz xjbqb8w x1v8p93f x1o3jo1z x16stqrj xv5lvn5
		   x1ejq31n x18oe1m7 x1sy0etr xstzfhl x972fbf x10w94by x1qhh985 x14e42zd x9f619 xzsf02u x1lliihq x15h3p50 x10emqs4 x1vr9vpq x1iyjqo2 
		   x10d0gm4 x1fhayk4 x16wdlz0 x3cjxhe xe9ewy2 x11lt19s xeuugli xlyipyv x1hcrkkg xfvqz1d x12vv892 x1hu168l xttzon8 x1sfh74k x3fqe8q
		    x185fvkj x1p97g3g xmtqnhx x11ig0mb xgmu6d7 x1quw8ve xx0ingd xp5op4 x1y44fgy xdzva22 xs8nzd4 x1fzehxr xha3pab')[0];
*/		 
		
		/* By TagName
		 * document.getElementsByTagName('input')[0];
		 */
		
		/* By CSS Selelctor
		 * document.querySelector('#_R_64qjbjb9pb6amH1_');
		 */
		
		/* By xpath
		 * document.evaluate("//input[@id='_R_66qjbjb9pb6amH1_']",document,null,XPathResult.FIRST_ORDERED_NODE_TYPE,null).singleNodeValue;
		 */
		//WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Actions action = new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		//WebElement element = (WebElement) js.executeScript("return document.getElementById('_R_64qjbjb9pb6amH1_')");
		//element.sendKeys("ID");
		
		
		//to enter text
//		js.executeScript("document.getElementById('_R_64qjbjb9pb6amH1_').value='id';");
//		Thread.sleep(2000);
//		js.executeScript("document.getElementsByName('email')[0].value='name'");
//		Thread.sleep(2000);
//		js.executeScript("document.getElementsByClassName('x1i10hfl xggy1nq xtpw4lu x1tutvks x1s3xk63 x1s07b3s x1a2a7pz xjbqb8w x1v8p93f x1o3jo1z x16stqrj xv5lvn5\r\n"
//				+ "		   x1ejq31n x18oe1m7 x1sy0etr xstzfhl x972fbf x10w94by x1qhh985 x14e42zd x9f619 xzsf02u x1lliihq x15h3p50 x10emqs4 x1vr9vpq x1iyjqo2 \r\n"
//				+ "		   x10d0gm4 x1fhayk4 x16wdlz0 x3cjxhe xe9ewy2 x11lt19s xeuugli xlyipyv x1hcrkkg xfvqz1d x12vv892 x1hu168l xttzon8 x1sfh74k x3fqe8q\r\n"
//				+ "		    x185fvkj x1p97g3g xmtqnhx x11ig0mb xgmu6d7 x1quw8ve xx0ingd xp5op4 x1y44fgy xdzva22 xs8nzd4 x1fzehxr xha3pab')[0].value='class'");
		//Thread.sleep(2000);
//		js.executeScript("document.getElementsByTagName('input')[0].value='tag'");
//		Thread.sleep(2000);
//		js.executeScript("document.querySelector('#_R_64qjbjb9pb6amH1_').value='css'");
//		js.executeScript("document.evaluate(\"//input[@id='_R_66qjbjb9pb6amH1_']\",document,null,XPathResult.FIRST_ORDERED_NODE_TYPE,null).singleNodeValue.value='xpath'");
		
		//to click
		//js.executeScript("document.evaluate(\"//a[.='Sign in into account']\",document,null,XPathResult.FIRST_ORDERED_NODE_TYPE,null).singleNodeValue.click()");
		
		//hight the webElement
//		js.executeScript("document.getElementById('firstName').style.border='5px orange solid'");
//		Thread.sleep(2000);
//		js.executeScript("document.getElementById('firstName').style.background='yellow'");
//		Thread.sleep(2000);
//		js.executeScript("document.getElementById('firstName').value='venky'");
//		Thread.sleep(2000);
//		js.executeScript("document.getElementById('firstName').setAttribute('style','border:4px pink dashed;background:green;color:yellow')");
		
		js.executeScript("window.scrollTo(0,500)");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,700)");
		Thread.sleep(2000);
		js.executeScript("document.getElementsByClassName('yard-auth-ty')[9].scrollIntoView()");
		driver.navigate().refresh();
		
		js.executeScript("arguments[0].value='venky'",driver.findElement(By.id("firstName")));
	}
	

}

