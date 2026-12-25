package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.openqa.selenium.support.locators.RelativeLocator.with;


public class RelativeLocatorWithWebTable {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/ui/webtable.html");
		
		
		WebElement usernameEle = driver.findElement(By.xpath("//td[text()='Joe.Root']"));
		
		driver.findElement(with(By.name("chkSelectRow[]")).toLeftOf(usernameEle)).click();
		

	}

}
