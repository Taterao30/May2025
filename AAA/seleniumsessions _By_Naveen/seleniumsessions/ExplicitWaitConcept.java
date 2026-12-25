package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitConcept {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		//2.2: Explicit Wait : for a specific element with a specific condition
				//2.2.1: WebDriverWait
				//2.2.2: FluentWait
		
		
		//Wait(I): until(); <---imp-- FlunetWait(c): until(){} + individual methods <--extends-- WebDriverWait(c): no methods
					
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By emailId = By.id("input-email");
		By password = By.id("input-password");
		By loginBtn = By.xpath("//input[@type='submit']");
		By logo = By.xpath("//img[@class='img-responsive']");
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement emailIdEle = wait.until(ExpectedConditions.presenceOfElementLocated(emailId));
//		emailIdEle.sendKeys("test@gmail.com");
//		
//		WebElement passwordEle = driver.findElement(password);
//		passwordEle.sendKeys("test@123");
//		
//		WebElement loginBtnEle = driver.findElement(loginBtn);
//		loginBtnEle.click();
//		
//		WebElement logoEle = wait.until(ExpectedConditions.presenceOfElementLocated(logo));
//		System.out.println(logoEle.isDisplayed());	
		
//		waitForElementPresence(emailId, 10).sendKeys("test@gmail.com");
//		getElement(password).sendKeys("test@123");
//		getElement(loginBtn).click();
//		boolean flag = waitForElementPresence(logo, 5).isDisplayed();
//		System.out.println(flag);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement emailIdEle = wait.until(ExpectedConditions.visibilityOfElementLocated(emailId));
		emailIdEle.sendKeys("test@gmail.com");
		
	}
	
	
	public static WebElement waitForElementPresence(By locator, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	public static WebElement waitForElementVisible(By locator, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	
	
	

}
