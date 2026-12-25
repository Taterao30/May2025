package seleniumsessions;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToVsGet {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {

		WebDriver driver = new ChromeDriver(); // launch chrome browser

		//driver.navigate().to("https://www.google.com");
		driver.navigate().to(new URL("https://www.google.com"));		
		
//		driver.navigate().to("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// enter url
//		Thread.sleep(5000);
//		//driver.get("https://www.google.com");
//		driver.navigate().to("https://www.google.com");
//
//		driver.navigate().back();
//		Thread.sleep(5000);
//
//		driver.navigate().forward();
//		Thread.sleep(5000);
//
//		driver.navigate().back();
		
		
		
		
		

	}

}

