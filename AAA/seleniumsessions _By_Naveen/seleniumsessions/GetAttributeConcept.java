package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeConcept {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales/");		
		
//		String placeholderVal = driver.findElement(By.id("input-firstname")).getAttribute("placeholder");
//		String nameVal = driver.findElement(By.id("input-firstname")).getAttribute("name");
//		String naveenVal = driver.findElement(By.id("input-firstname")).getAttribute("naveen");
//
//
//		System.out.println(placeholderVal);
//		System.out.println(nameVal);
//		System.out.println(naveenVal);

		
//		driver.findElement(By.id("Form_getForm_FullName")).sendKeys("Tom Automation");
//		String enteredVal = driver.findElement(By.id("Form_getForm_FullName")).getAttribute("value");
//		System.out.println(enteredVal);
		
		
		By fullName = By.id("Form_getForm_FullName");
		
		ElementUtil elUtil = new ElementUtil(driver);
		elUtil.doSendKeys(fullName, "Naveen Automation");
		
		String placeholder_FullName = elUtil.getElementAttribute(fullName, "placeholder");
		String enteredVal = elUtil.getElementAttribute(fullName, "value");
		
		System.out.println(placeholder_FullName);
		System.out.println(enteredVal);
		
					
		
		
		
	}
	
	
	
	

}
