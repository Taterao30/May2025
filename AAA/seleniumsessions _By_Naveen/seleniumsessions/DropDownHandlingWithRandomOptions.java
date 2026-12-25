package seleniumsessions;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandlingWithRandomOptions {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales/");
		
		Select select = new Select(driver.findElement(By.id("Form_getForm_Country")));
		
//		int midIndex = select.getOptions().size()/2;
//		select.selectByIndex(midIndex);
		
		//random option: 1 to 233
		
		Random random = new Random();
		int randomIndex = random.nextInt(select.getOptions().size()); // 1 to 233
		System.out.println(randomIndex);
		select.selectByIndex(randomIndex);
		
		int min = 100;
		int max = 200;
		
		int rangeNum = random.nextInt((max-min)+1) + min;
		System.out.println(rangeNum);
		select.selectByIndex(rangeNum);

		
		
		
		

	}

}
