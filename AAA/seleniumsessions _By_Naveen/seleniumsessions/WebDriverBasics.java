package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverBasics {

	public static void main(String[] args) {

		// launch chrome browser:
		// ChromeDriver driver = new ChromeDriver(); //launch chrome browser

		//Automation Steps:
		WebDriver driver = new ChromeDriver(); //launch chrome browser
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");//enter url

		String title = driver.getTitle(); //get the title
		System.out.println("title : " + title);

		//verification point/checkpoint/assertion: exp vs act
		if (title.equals("Account Login")) {
			System.out.println("title is correct -- PASS");
		} else {
			System.out.println("title is not correct -- FAIL");
		}
		
		//Automation Steps + verification(assertions) = Automation Testing

		String url = driver.getCurrentUrl();//get the current url
		System.out.println("url : " + url);

		if (url.contains("account/login")) {
			System.out.println("url is correct -- PASS");
		} else {
			System.out.println("url is not correct -- FAIL");
		}

		driver.quit(); // close the browser

	}

}
