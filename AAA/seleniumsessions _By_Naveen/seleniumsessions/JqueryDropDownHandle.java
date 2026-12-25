package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JqueryDropDownHandle {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");

		driver.findElement(By.id("justAnInputBox")).click();

		Thread.sleep(4000);

		By choices = By.xpath("(//div[@class='comboTreeDropDownContainer'])[1]//li/span[@class='comboTreeItemTitle']");

		// selectChoice(choices, "choice 2");

		// selectChoice(choices, "choice 2", "choice 3", "choice 7", "choice 6 2 1");

		selectChoice(choices, "ALL");

	}

	// tc1: single selection: choice 2
	// tc2: multiple selection: choice 2, choice 3, choice 7, choice 6 2 1
	// tc3: all choices
	
	
	/**
	 * this methos is able to handle three use cases:
	 * 1. single selection: choice 2
	 * 2. multiple selection: choice 2, choice 3, choice 7, choice 6 2 1
	 * 3. all choices: please pass "all" as a value: example: selectChoice(choices, "all");
	 * @param locator
	 * @param choiceValue
	 */
	public static void selectChoice(By locator, String... choiceValue) {

		List<WebElement> choicesList = driver.findElements(locator);

		System.out.println("total choices: " + choicesList.size());

		if (choiceValue[0].trim().toLowerCase().contains("all")) {
			// select all choices:
			for (WebElement e : choicesList) {
				e.click();
			}
		}

		else {

			for (WebElement e : choicesList) {
				String text = e.getText();// choice 1
				System.out.println(text);

				for (String value : choiceValue) {
					if (text.trim().equals(value)) {
						e.click();
						break;
					}
				}

			}

		}

	}

}
