package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SVGElementConcept {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://petdiseasealerts.org/forecast-map");
		Thread.sleep(3000);		
		
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'map-instance')]")));
		
		//css: svg#map-svg g.region path
		//xpath: //*[local-name()='svg' and @id='map-svg']//*[local-name()='g' and @class='region']//*[local-name()='path']")
		//xpath: //*[name()='svg' and @id='map-svg']//*[name()='g' and @class='region']//*[name()='path']
		
		List<WebElement> regionsList = driver
			.findElements(
					By.xpath("//*[local-name()='svg' and @id='map-svg']//*[local-name()='g' and @class='region']//*[local-name()='path']"));
		
		
		System.out.println(regionsList.size());
		Actions act = new Actions(driver);
		
		for(WebElement e : regionsList) {
			act.moveToElement(e).perform();
			String name = e.getAttribute("name");
			System.out.println(name);
			Thread.sleep(500);	
		}
		
		
		
	}

}
