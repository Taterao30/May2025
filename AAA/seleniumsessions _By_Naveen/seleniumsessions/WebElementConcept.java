package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();//sid=123
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		
		//find the element + perform action (click, sendKeys, getText, isDisplayed, ...)
		
		//1.
//		driver.findElement(By.id("input-email")).sendKeys("naveen@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("test@123");
		
		//2.
//		WebElement emailIdEle = driver.findElement(By.id("input-email"));
//		WebElement passwordEle = driver.findElement(By.id("input-password"));
//		
//		emailIdEle.sendKeys("naveen@gmail.com");
//		passwordEle.sendKeys("test@123");
		
		//3. using By locator - OR:
//		By emailId = By.id("input-email");
//		By password = By.id("input-password");
//		
//		WebElement emailIdEle = driver.findElement(emailId);
//		WebElement passwordEle = driver.findElement(password);
//		
//		emailIdEle.sendKeys("naveen@gmail.com");
//		passwordEle.sendKeys("test@123");

		//4. using By locator + util function
//		By emailId = By.id("input-email");
//		By password = By.id("input-password");
//		
//		WebElement emailIdEle = getElement(emailId);
//		WebElement passwordEle = getElement(password);
//		
//		emailIdEle.sendKeys("naveen@gmail.com");
//		passwordEle.sendKeys("test@123");
		
		
		//5. using By locator + util function: getElement , sendKeys
//		By emailId = By.id("input-email");
//		By password = By.id("input-password");
//		
//		doSendKeys(emailId, "naveen@gmail.com");
//		doSendKeys(password, "test@123");
		
		
		//6. using By locator + ElementUtil Class : getElement , sendKeys
		By emailId = By.id("input-email");
		By password = By.id("input-password");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.doSendKeys(emailId, "naveen@gmail.com");
		eleUtil.doSendKeys(password, "test@123");
		
		
	}
	
	public static void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
