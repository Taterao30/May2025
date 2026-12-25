package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForFrame {
	
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();// browser - chrome

		// page
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");// page

		By image = By.xpath("//img[@title = 'Vehicle-Registration-Forms-and-Examples']");
		By frameLocator = By.xpath("//iframe[contains(@id, 'frame-one')]");
		By title = By.id("RESULT_TextField-1");

		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.waitForElementVisible(image, 10).click();

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));
		
		waitForFrameAndSwitchToIt(frameLocator, 10);

		eleUtil.waitForElementVisible(title, 5).sendKeys("Test Automation");

		driver.switchTo().defaultContent();

		String header = driver.findElement(By.cssSelector(".details__form-preview-title")).getText();
		System.out.println(header);
		
	}
	
	
	public static void waitForFrameAndSwitchToIt(By frameLocator, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));
	}
	
	public static void waitForFrameAndSwitchToIt(int frameIndex, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIndex));
	}
	
	public static void waitForFrameAndSwitchToIt(String frameIDOrName, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIDOrName));
	}
	
	public static void waitForFrameAndSwitchToIt(WebElement frameElement, long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
	}
	
	
	
	
	

}
