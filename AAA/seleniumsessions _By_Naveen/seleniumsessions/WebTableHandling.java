package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableHandling {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/ui/webtable.html");
		
		selectUsername("Joe.Root");
		selectUsername("John.Smith");
		selectUsername("Sarah.Johnson");


	}

	public static void selectUsername(String username) {
		driver.findElement(By.xpath("//td[text()='"+username+"']/preceding-sibling::td/input[@type='checkbox']")).click();

	}

}

