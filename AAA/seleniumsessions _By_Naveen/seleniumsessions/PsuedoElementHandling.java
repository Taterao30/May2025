package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PsuedoElementHandling {

	public static void main(String[] args) {

		//::before ::after 
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String jsScript = "return window.getComputedStyle(document.querySelector('label[for=\"input-firstname\"]'), '::before').getPropertyValue('content');";
		String colorScript = "return window.getComputedStyle(document.querySelector('label[for=\"input-firstname\"]'), '::before').getPropertyValue('color');";

		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		String mandatoryText = js.executeScript(jsScript).toString();
		
		System.out.println(mandatoryText);
		if(mandatoryText.contains("*")) {
			System.out.println("FN is a mandatory field");
		}
		
		String colorValue = js.executeScript(colorScript).toString();
		System.out.println(colorValue);
		if(colorValue.contains("rgb(255, 0, 0)")) {
			System.out.println("Color Red is present");
		}
		
		String bgColorContinueBtn = driver.findElement(By.xpath("//input[@type='submit']")).getCssValue("backgroundColor");
		System.out.println(bgColorContinueBtn);
		
	}

}
