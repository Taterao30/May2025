package seleniumsessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeSettingsShadowDOM {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("chrome://settings/");
		
		
		String jspath = "return document.querySelector(\"body > settings-ui\").shadowRoot.querySelector(\"#toolbar\").shadowRoot.querySelector(\"#search\").shadowRoot.querySelector(\"#searchInput\")";
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement searchEle =
				(WebElement)js.executeScript(jspath);
		
		//HTML Element ---> WebElement
		
		searchEle.sendKeys("notification");
		
	}

}


//SVG: special xpath(local-name() and name()) / normal CSS
//Psuedo Elements: JavascriptExecutor 
//SHADOW DOM: Get the JS Path ---> use JavascriptExecutor to get the HTML Element ---> WebElement---> action
//shdown dom: xpath is not supported, it always uses css with js path(querySelector -- css)