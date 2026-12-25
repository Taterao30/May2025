package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitFeatures {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://google.com");
		
		By emailId = By.id("input-email11");
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait
//			.pollingEvery(Duration.ofSeconds(1))
//				.ignoring(NoSuchElementException.class)
//					.withMessage("---element is not found-----");
//		
//		WebElement usernameEle = wait.until(ExpectedConditions.visibilityOfElementLocated(emailId));
//		usernameEle.sendKeys("test@gmail.com");
		
		//WebDriverWait with FluentWait class features: pollingTime, ignoring, withMessg
		

		//Wait(I): until();  <--- FlunetWait(C): until(){} + other methods <---- WebDriverWait(C): no methods + inherited methods

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
									.withTimeout(Duration.ofSeconds(10))
										.pollingEvery(Duration.ofSeconds(1))
											.ignoring(NoSuchElementException.class)
												.withMessage("---element is not found-----");
		
		WebElement usernameEle = wait.until(ExpectedConditions.visibilityOfElementLocated(emailId));
		usernameEle.sendKeys("test@gmail.com");
		
	}

}
