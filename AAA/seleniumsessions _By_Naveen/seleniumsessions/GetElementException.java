package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetElementException {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		// create the webelement(FE) + perform action

		try {
			driver.findElement(By.id("input-firstname11")).sendKeys("Naveen");
		} catch (NoSuchElementException e) {
			System.out.println("element is not found using this locator");
			e.printStackTrace();
		}

		driver.quit();
		
		
	}

}
