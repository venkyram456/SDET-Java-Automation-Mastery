package calender;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CurrentDate {

	public static void main(String[] args) throws Exception  {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Actions action = new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");
		int day =1;
		
		//selecting current month and day
//		driver.findElement(By.id("first_date_picker")).click();
//		driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//a[.="+day+"]")).click();
		
		//selecting current month and date with some previous and next month dates
//		driver.findElement(By.id("second_date_picker")).click();
//		driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//td[not(contains(@class,' ui-datepicker-other-month '))]/a[.="+day+"]")).click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		driver.findElement(By.id("first_date_picker")).click();
		selectDate(driver,"29/09/1998");
		}
	public static void selectDate(WebDriver driver,String date) throws ParseException {
		Calendar calendar = Calendar.getInstance();
		SimpleDateFormat targetDates = new SimpleDateFormat("dd/MM/yyy");
		targetDates.setLenient(false);
		Date targetDateFormat = targetDates.parse(date);
		calendar.setTime(targetDateFormat);
		int targetMonth = calendar.get(Calendar.MONTH);
		int targetYear = calendar.get(Calendar.YEAR);
		int targetDay = calendar.get(Calendar.DAY_OF_MONTH);
		
		String current = driver.findElement(By.className("ui-datepicker-title")).getText();
		SimpleDateFormat currendDates = new SimpleDateFormat("MMM yyyy");
		currendDates.setLenient(false);
		Date currentDateFormat = currendDates.parse(current);
		calendar.setTime(currentDateFormat);
		int currentMonth = calendar.get(Calendar.MONTH);
		int currentYear = calendar.get(Calendar.YEAR);
		
		while(currentMonth > targetMonth || currentYear > targetYear ) {
			driver.findElement(By.xpath("//a[@title='Prev']")).click();
			 current = driver.findElement(By.className("ui-datepicker-title")).getText();
			 currendDates = new SimpleDateFormat("MMM yyyy");
			currendDates.setLenient(false);
			 currentDateFormat = currendDates.parse(current);
			calendar.setTime(currentDateFormat);
			 currentMonth = calendar.get(Calendar.MONTH);
		    currentYear = calendar.get(Calendar.YEAR);
			
		}
		
		while(currentMonth < targetMonth || currentYear < targetYear ) {
			driver.findElement(By.xpath("//a[@title='Next']")).click();
			 current = driver.findElement(By.className("ui-datepicker-title")).getText();
			 currendDates = new SimpleDateFormat("MMM yyyy");
			currendDates.setLenient(false);
			 currentDateFormat = currendDates.parse(current);
			calendar.setTime(currentDateFormat);
			 currentMonth = calendar.get(Calendar.MONTH);
		    currentYear = calendar.get(Calendar.YEAR);
			
		}
		
		
		if(currentMonth == targetMonth && currentYear == targetYear) {
			driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//td[not(contains(@class,' ui-datepicker-other-month '))]/a[.="+targetDay+"]")).click();
		}
		
		
	}

}
