package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalLinks {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		//FEs --> multiple elements ---> return List<WebElement>
		//FE --> single element ---> WebElement + click, SK, isDisplayed
		
		//total links on the page
		//print the text of each link on the console
		//do not include those links which have blank text/no text
		//find out the broken link -- later
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		
		System.out.println("Total number of links: " + allLinks.size());
		
		//iterate the list: for each loop:
		
		for(WebElement e : allLinks) {
			String text = e.getText(); 			
				if(text.length() != 0) {
					System.out.println(text);
				}
		}
		
		System.out.println("-----------");
		
		//index for loop: 
		for(int i=0; i<allLinks.size(); i++) {
			String text = allLinks.get(i).getText();
			if(text.length() != 0) {
				System.out.println(text);
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
