package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorChain {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//ParentElemnt ---> Child Element
		//ParentElemnt1 --> ParentElemnt2 --> ParentElemnt3 ---> Child Element
		
		driver.findElement(By.id("account"))
					.findElement(By.id("input-firstname"))
							.sendKeys("naveen");
		
		driver.findElement(By.cssSelector("fieldset#account input#input-firstname")).sendKeys("naveen");
		
		
		

	}

}
