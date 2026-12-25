package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownWithoutUsingSelect {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales/");

		List<WebElement> optionsList = driver.findElements(By.cssSelector("select#Form_getForm_Country > option"));

		System.out.println("total options: " + optionsList.size());

		for (WebElement e : optionsList) {
			String text = e.getText();
			if (text.trim().equals("India")) {
				e.click();
				break;
			}
		}

	}
	

}
