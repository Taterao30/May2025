package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsContextMenuRightClick {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		Actions act = new Actions(driver);
		
		act
			.contextClick(driver.findElement(By.cssSelector("span.context-menu-one")))
				.perform();
		
		
		driver.findElement(By.xpath("//span[text()='Copy']")).click();
		

	}

}
