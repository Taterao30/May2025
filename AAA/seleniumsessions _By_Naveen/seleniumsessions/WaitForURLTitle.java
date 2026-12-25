package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForURLTitle {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://classic.crmpro.com/");

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.titleContains("customer relationship management123"));
//		String title = driver.getTitle();
//		System.out.println(title);
		
		String title = waitForTitleContains("customer relationship management", 5);
		System.out.println(title);
		
		driver.findElement(By.linkText("Pricing")).click();
		
		
		String url = waitForURLContains("pricing.html", 5);
		System.out.println(url);
	}
	
	public static String waitForURLContains(String urlValue, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try {
			wait.until(ExpectedConditions.urlContains(urlValue));
		} catch (TimeoutException e) {
			System.out.println(urlValue + " is not found");
			e.printStackTrace();
		}

		return driver.getCurrentUrl();
	}
	
	public static String waitForURLToBe(String urlValue, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try {
			wait.until(ExpectedConditions.urlToBe(urlValue));
		} catch (TimeoutException e) {
			System.out.println(urlValue + " is not found");
			e.printStackTrace();
		}

		return driver.getCurrentUrl();
	}
	
	
	
	

	public static String waitForTitleContains(String titleValue, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try {
			wait.until(ExpectedConditions.titleContains(titleValue));
			return driver.getTitle();
		} catch (TimeoutException e) {
			System.out.println(titleValue + " is not found");
			e.printStackTrace();
			return null;
		}

	}
	
	
	public static String waitForTitleIs(String titleValue, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try {
			wait.until(ExpectedConditions.titleIs(titleValue));
			return driver.getTitle();
		} catch (TimeoutException e) {
			System.out.println(titleValue + " is not found");
			e.printStackTrace();
			return null;
		}

	}

}
