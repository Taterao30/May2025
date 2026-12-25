package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsTabSequence {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		Actions act = new Actions(driver);
		
		WebElement firstNameEle = driver.findElement(By.id("input-firstname"));
		
		act.sendKeys(firstNameEle, "Anurag")
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys("Sharma")
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys("anuragsharma@gmail.com")
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys("8765432124")
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys("Sharma@123")
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys("Sharma@123")
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys(Keys.SPACE)
			.sendKeys(Keys.TAB)
			.pause(200)
			.sendKeys(Keys.ENTER)
				.build()
					.perform();
		
		
	}

}
