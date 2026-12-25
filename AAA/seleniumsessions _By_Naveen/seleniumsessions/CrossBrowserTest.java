package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CrossBrowserTest {

	static WebDriver driver; //null

	public static void main(String[] args) {

		String browser = "edge";

		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("plz pass the right browser...." + browser);
			throw new BrowserException("INVALID BROWSER");
		}

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// enter url

		String title = driver.getTitle(); // get the title
		System.out.println("title : " + title);

		// verification point/checkpoint/assertion: exp vs act
		if (title.equals("Account Login")) {
			System.out.println("title is correct -- PASS");
		} else {
			System.out.println("title is not correct -- FAIL");
		}

		String url = driver.getCurrentUrl();// get the current url
		System.out.println("url : " + url);

		if (url.contains("account/login")) {
			System.out.println("url is correct -- PASS");
		} else {
			System.out.println("url is not correct -- FAIL");
		}

		driver.quit(); // close the browser

	}

}
