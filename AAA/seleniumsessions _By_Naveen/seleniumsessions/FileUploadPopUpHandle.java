package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopUpHandle {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://practice.expandtesting.com/upload");
		
		driver.findElement(By.id("fileInput")).sendKeys("/Users/naveenautomationlabs/Desktop/mypic.png");
		
		
	}

}
