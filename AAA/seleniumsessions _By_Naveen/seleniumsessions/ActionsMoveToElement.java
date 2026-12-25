package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElement {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.spicejet.com/");
		
//		WebElement addOns = driver.findElement(By.xpath("//div[text()='Add-ons']"));
//		
//		Actions act = new Actions(driver);
//		
//		act.moveToElement(addOns).perform();
//		//act.moveToElement(addOns).build().perform();
//		
//		Thread.sleep(1000);
//		
//		driver.findElement(By.xpath("//div[text()='Visa Services']")).click();
		
		By spiceClub = By.xpath("//div[text()='SpiceClub']");
		By usePoints = By.xpath("//div[text()='Use Points']");
		
		handleMenu(spiceClub, usePoints);

	}
	
	public static void handleMenu(By parentLocator, By childLocator) {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(parentLocator)).perform();
		getElement(childLocator).click();
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
