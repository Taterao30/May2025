package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWaitConcept {

	public static void main(String[] args) {
		
		//Implicitly Wait : global wait: by default it will be applied for all the web elements
		//wont be applied for a specific element
		//it will work only for the web elements
		//wont work with non web elements: title, url, alert popup
		
		WebDriver driver = new ChromeDriver();
		//login page:
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement logo = driver.findElement(By.xpath("//img[@alt='naveenopencart']"));
		WebElement username = driver.findElement(By.cssSelector("#input-email"));
		
		//e3 e4 e5 
		
		//home page: 20 secs:
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		
//		//e6 e7 e8
//		
//		//login page: 10 secs:
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		
//		//register page: 5 secs:
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		
//		//forgot pwd page: 0 sec: nullification of imp wait
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
//		//e e e e: 0 sec
		

	}

}
