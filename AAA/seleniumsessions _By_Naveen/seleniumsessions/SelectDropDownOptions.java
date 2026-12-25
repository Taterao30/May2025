package seleniumsessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownOptions {

	static WebDriver driver;

	public static void main(String[] args) {
		
		//DropDown -- html tag: <select>
		//Use Select class in selenium
		
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales/");		
		
		By country = By.id("Form_getForm_Country");
//		WebElement countryEle = driver.findElement(country);
//		Select countrySelect = new Select(countryEle);
//		
//		List<WebElement> countryOptionsList = countrySelect.getOptions();
//		System.out.println("total options: " + countryOptionsList.size());
//		
//		for(WebElement e : countryOptionsList) {
//			String text = e.getText();
//			System.out.println(text);
//		}
		
		List<String> countryList = getDropDownOptionsTextList(country);
		System.out.println(countryList);//[asas, sasas, sasasa, ....] -- 233
		
//		List<String> expectedCountryList = new ArrayList<String>();
//		expectedCountryList.add("India");
//		expectedCountryList.add("Brazil");
//		expectedCountryList.add("Austria");
		
		
		List<String> expectedCountryList = Arrays.asList("India", "Brazil", "Austria");
		
		if(countryList.containsAll(expectedCountryList)) {
			System.out.println("3 expected countires are present in the dropdown");
		}
		else {
			System.out.println("3 expected countires are not present in the dropdown");
		}
		
		
	}
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	
	public static int getDropDownOptionsCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
	}
	
	public static List<String> getDropDownOptionsTextList(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> optionsList = select.getOptions();
		List<String> optionsTextList = new ArrayList<String>();//pc=0, vc=10; []
		
		for(WebElement e : optionsList) {
			String text = e.getText();
			optionsTextList.add(text);
		}
		
		return optionsTextList;
		
	}
	
}
