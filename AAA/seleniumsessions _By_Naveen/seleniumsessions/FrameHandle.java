package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandle {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();//browser
		driver.get("http://www.londonfreelance.org/courses/frames/index.html");//page
		
		//switch to frame:
		//driver.switchTo().frame(2);//index
		//driver.switchTo().frame("main");//name or id
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='top.html']")));//frame webelement
		
		String header = driver.findElement(By.tagName("h2")).getText();
		System.out.println(header);
		
		
		

	}

}
