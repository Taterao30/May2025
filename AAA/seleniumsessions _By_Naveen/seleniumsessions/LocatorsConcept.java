package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsConcept {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
				
		//I
		//1. id: its a unique attribute: can not be duplicate
		driver.findElement(By.id("input-firstname")).sendKeys("testing");
		
		//II
		//2. name: it can be unique attribute: can be duplicate
		driver.findElement(By.name("lastname")).sendKeys("automation");
		
		//III
		//3. className: its not a unique attribute: most of the time, its duplicate
		//fragile, risky, flaky
		driver.findElement(By.className("form-control")).sendKeys("test@gmail.com");
		boolean isLogoExist = driver.findElement(By.className("img-responsive")).isDisplayed();
		System.out.println(isLogoExist);
		
		
		//4. xpath: its not an attribute; its the address of the element in HTML DOM
		driver.findElement(By.xpath("//*[@id=\"input-telephone\"]")).sendKeys("98989898989");
		
		//5. cssSelector: its not an attribute
		driver.findElement(By.cssSelector("#input-password")).sendKeys("test@123");
		
		//6. linkText: text of the link; it will work only for the links; its not an attribute
		// htmltag: <a href=https://google.com class=test-google   Forgotten Password>
		//<a href="https://naveenautomationlabs.com/forgotten" class="list-group-item">Forgotten Password</a>
		//driver.findElement(By.linkText("Forgotten Password")).click();
		
		//7. partialLinkText: partial text of the link; it will work only for the links; its not an attribute
		//driver.findElement(By.partialLinkText("Forgotten")).click();
		
		//a: Forgotten Username
		//a: Forgotten Password
		
		//8. tagName: html tag <h1 <a <input <div <button
		String headerValue = driver.findElement(By.tagName("h1")).getText();
		System.out.println(headerValue);

		if(headerValue.equals("Register Account")) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
				

	}

}
