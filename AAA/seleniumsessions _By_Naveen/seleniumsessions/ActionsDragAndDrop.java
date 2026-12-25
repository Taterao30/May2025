package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDragAndDrop {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		
		By sourceEle = By.id("draggable");
		By targetEle = By.id("droppable");
		
		Actions act = new Actions(driver);
		
//		act
//			.dragAndDrop(driver.findElement(sourceEle), driver.findElement(targetEle))
//					.perform();

		
		act
			.clickAndHold(driver.findElement(sourceEle))
				.moveToElement(driver.findElement(targetEle))
					.release()
							.perform();
		

	}

}
