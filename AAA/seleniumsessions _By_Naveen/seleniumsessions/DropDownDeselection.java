package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownDeselection {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://html.com/attributes/select-multiple/");
		
		//By
		//WebElement
		
		//select tag with multiple attribute must be there
		
		Select select = new Select(driver.findElement(By.xpath("//select")));
		
		
		System.out.println(select.isMultiple());//true		
		
		select.selectByValue("American");
		select.selectByValue("Greater");
		select.selectByValue("Lesser");
		
		int count = select.getAllSelectedOptions().size();
		System.out.println(count);
		
		Thread.sleep(2000);

		select.deselectByValue("Greater");
		select.deselectByValue("Lesser");
		
		Thread.sleep(2000);

		select.selectByValue("Greater");
		select.selectByValue("Lesser");

		Thread.sleep(2000);

		select.deselectAll();
		

	}

}
