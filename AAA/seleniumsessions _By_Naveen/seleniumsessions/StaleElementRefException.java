package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StaleElementRefException {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		
		//DOM v1
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

//		WebElement username = driver.findElement(By.id("input-email"));//DOM v1
//
//		username.sendKeys("naveen@gmail.com"); //DOM v1
//				
//		driver.navigate().refresh();//refresh the page -- DOM is also refreshed
//		//DOM v2
//		
//		//username = driver.findElement(By.id("input-email"));
//		
//		username.sendKeys("tom@gmail.com");
		
		By username = By.id("input-email11");
		
//		getElement(username).sendKeys("naveen@gmail.com");
//		driver.navigate().refresh();
//		getElement(username).sendKeys("tom@gmail.com");
		
		
		getElement(username, 10).sendKeys("test@gmail.com");

		
	}
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static WebElement getElement(By locator, long timeout) {
		try {
			return driver.findElement(locator);
		}
		catch(NoSuchElementException e) {
			System.out.println("Element is not found using : " + locator);
			e.printStackTrace();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		}
	}
	
	
	
	
	
	
	
	
	

}
