package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalImages {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		//FEs --> multiple elements ---> return List<WebElement>
		//FE --> single element ---> WebElement + click, SK, isDisplayed
		
		//total images on the page
		
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		
		List<WebElement> imagesList = driver.findElements(By.tagName("img"));
		System.out.println("total images: " + imagesList.size());
		
	}

}
