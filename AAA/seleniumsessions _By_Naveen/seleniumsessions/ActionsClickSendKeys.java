package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClickSendKeys {
	
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		By firstname = By.id("input-firstname");
		WebElement firstnameEle = driver.findElement(firstname);
		
		By policyCheck = By.name("agree");
		WebElement policyCheckEle = driver.findElement(policyCheck);

		
		//firstnameEle.sendKeys(keysToSend);
		
		
		Actions act = new Actions(driver);
		act.sendKeys(firstnameEle, "Naveen Automation").perform();
		//movetToElement(fn) --> click(fn)--->sendKeys(value)
		
		act.click(policyCheckEle).perform();
		//moveToElement() --> click()
		
		//Actions -- Sel 4.x: WebDriverW3C recommended
		
		
	}
	
	
	
	
	
	

}
