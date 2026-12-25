package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverWaitPollingTime {

	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By emailId = By.id("input-email11");
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));//TT = 10, PT = 500ms=0.5 sec

		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10), Duration.ofSeconds(1));//TT=10, PT = 1 sec = 1000ms
		WebElement usernameEle = wait.until(ExpectedConditions.visibilityOfElementLocated(emailId));
		usernameEle.sendKeys("test@gmail.com");
				
	}

}
