package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.openqa.selenium.support.locators.RelativeLocator.with;


public class RelativeLocatorPrivacyPolicyCheckBox {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		WebElement privacyPolicy = driver.findElement(By.cssSelector(".agree"));
		WebElement continueBtn = driver.findElement(By.xpath("//input[@type='submit']"));
		WebElement firstNameLabel = driver.findElement(By.cssSelector("label[for='input-firstname']"));
		
		driver.findElement(with(By.name("agree"))
								.toRightOf(privacyPolicy)
									.toLeftOf(continueBtn)).click();
										
		driver.findElement(with(By.id("input-firstname")).toRightOf(firstNameLabel)).sendKeys("Naveen");
		
		String privacyPolicyText = 
							driver.findElement(with(By.cssSelector("form div.pull-right")).near(privacyPolicy)).getText();
		
		System.out.println(privacyPolicyText);
		
	}

}
