package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsScrolling {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		Thread.sleep(5000);

		Actions act = new Actions(driver);
		
		//partial scrolling:
//		act.sendKeys(Keys.PAGE_DOWN).perform();
//		Thread.sleep(3000);
//		act.sendKeys(Keys.PAGE_UP).perform();
		
		//mac: command + arrow down/up
		//windows: control + arrow down/up
//		act.sendKeys(Keys.COMMAND).sendKeys(Keys.END).perform();//go to the footer of the page:
//		Thread.sleep(3000);
//		act.sendKeys(Keys.COMMAND).sendKeys(Keys.HOME).perform(); //go to the top of the page:
//		Thread.sleep(3000);
//		act.sendKeys(Keys.COMMAND).sendKeys(Keys.END).perform();
//		Thread.sleep(3000);
//		act.sendKeys(Keys.COMMAND).sendKeys(Keys.HOME).perform();
		
		//amazon.in
		//scroll to element: scrollIntoView: 4.x
//		act
//			.scrollToElement(driver.findElement(By.linkText("Careers")))
//				.pause(2000)
//				.click(driver.findElement(By.linkText("Help")))
//					.perform();
					
		
		act.scrollToElement(driver.findElement(By.linkText("OpenCart")))
					.pause(2000)
						.click(driver.findElement(By.linkText("Delivery Information")))
							.perform();
		
		
	}

}
