package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalDropDownValues {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		//FEs --> multiple elements ---> return List<WebElement>
		//FE --> single element ---> WebElement + click, SK, isDisplayed
		
		//total number of options inside the country drop down
		
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales/");	
		
		List<WebElement> optionsList = driver.findElements(By.xpath("//select[@id='Form_getForm_Country']/option"));
		
		System.out.println("total options: " + optionsList.size());
		
		for(WebElement e : optionsList) {
			String text = e.getText();
			System.out.println(text);
		}
		

	}

}
