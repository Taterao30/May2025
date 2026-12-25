package seleniumsessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserWindowHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/en/contact-sales/"); //parent window
		
		//link: <a target="_blank" --> it will open in a new tab
		
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".CybotCookiebotBannerCloseButton")).click();

		Actions act = new Actions(driver);
		act.click(driver.findElement(By.linkText("Contact Us"))).perform(); //child window
		
		
		//part 1 : get window ids (handles):
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();
		
		String parentWindowId = it.next();
		System.out.println("parent widnow id : " + parentWindowId);
		
		String childWindowId = it.next();
		System.out.println("child widnow id : " + childWindowId);
		
		//part 2: switching work:
		driver.switchTo().window(childWindowId);
		String childWindowTitle = driver.getTitle();
		System.out.println("child window title: " + childWindowTitle);
		
		//close the child window: close();
		driver.close();
		
		//driver is lost: driver has to come back to the parent window
		driver.switchTo().window(parentWindowId);
		String parentWindowTitle = driver.getTitle();
		System.out.println("parent window title: " + parentWindowTitle);
		
		driver.quit();//close the parent window
		
		
	}

}
