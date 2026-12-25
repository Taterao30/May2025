package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownHandling {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		//DropDown -- html tag: <select>
		//Use Select class in selenium
		
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales/");
		
//		By country = By.id("Form_getForm_Country");
//		WebElement countryEle = driver.findElement(country);
//		Select countrySelect = new Select(countryEle);
//
//		countrySelect.selectByIndex(5);//month drop down --> May
//		countrySelect.selectByVisibleText("Australia");
//		countrySelect.selectByValue("Brazil");
//		
//		
//		
//		By NoOfEmployees = By.id("Form_getForm_NoOfEmployees");
//		WebElement NoOfEmployeesEle = driver.findElement(NoOfEmployees);
//		Select noOfEmpSelect = new Select(NoOfEmployeesEle);
//		
//		noOfEmpSelect.selectByVisibleText("200 - 1,000");
		
		//1 DD --> 1 Select Obj
		//5 DD --> 5 select obj
		//20 DD --> 20 Select Obj
		
		By country = By.id("Form_getForm_Country");
		By NoOfEmployees = By.id("Form_getForm_NoOfEmployees");
		
		ElementUtil elUtil = new ElementUtil(driver);
		elUtil.doDropDownSelectByVisibleText(country, "India");
		elUtil.doDropDownSelectByValue(NoOfEmployees, "200 - 1,000");
		
		
//		doDropDownSelectByIndex(country, 5);
//		doDropDownSelectByIndex(NoOfEmployees, 2);
//		
//		doDropDownSelectByVisibleText(country, "India");
		
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	
	public static void doDropDownSelectByIndex(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}
	
	public static void doDropDownSelectByVisibleText(By locator, String visibleText) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(visibleText);
	}
	
	public static void doDropDownSelectByValue(By locator, String optionValue) {
		Select select = new Select(getElement(locator));
		select.selectByValue(optionValue);
	}
	
	
	
	
	
	
	
	
	
	

}
