package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMElement {

	public static void main(String[] args) {

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testing.qaautomationlabs.com/shadow-dom.php");
		
		//Browser ---> Page ---> shadow host element(DOM) ---> element
		
		//JSPath: will provide one Javascript; run this JS using JSExecutor
		
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement divElement =
				(WebElement)js.executeScript("return document.querySelector(\"#shadow-host\").shadowRoot.querySelector(\"div\")");
		
		//HTML Element ---> WebElement
		
		String text = divElement.getText();
		System.out.println(text);
		
		
		
		
		
	}

}
