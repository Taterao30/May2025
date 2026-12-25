package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysWithCharSequence {

	public static void main(String[] args) {
		
		//CharSequence (I)
				//String, StringBuffer, StringBuilder
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		driver.findElement(By.id("input-firstname"))
							.sendKeys("Naveen", "Automation", "Labs");
		
		String emailPrefix = "naveenautomation";
		StringBuffer uniqueValue = new StringBuffer("_testing");
		StringBuilder uniqueNumber = new StringBuilder("_123");
		String domain = "nal.com";
		
		driver.findElement(By.id("input-email")).sendKeys(emailPrefix, uniqueValue, uniqueNumber, "@", domain);
		
	}

}
