package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtil {

	private WebDriver driver;

	/**
	 * This method is used to init the driver on the basis of browsername.
	 * 
	 * @param browserName
	 * @return it returns the driver
	 */
	public WebDriver initDriver(String browserName) {
		System.out.println("browser name : " + browserName);

		switch (browserName.toLowerCase().trim()) {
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
			System.out.println("Plz pass the right browser...." + browserName);
			throw new BrowserException("INVALID BROWSER");
		}

		return driver;

	}

	/**
	 * this is used to enter the url in the browser
	 * 
	 * @param url
	 */
	public void enterUrl(String url) { // google.com

		if (url == null) {
			throw new BrowserException("INVALID URL - URL can not be null");
		}

		if (url.indexOf("http") != 0) {
			throw new BrowserException("INVALID URL - http or https is missing in the url");
		}

		driver.get(url);
	}

	/**
	 * get the page title and return.
	 * @return
	 */
	public String getPageTitle() {
		String title = driver.getTitle();
		System.out.println("page title: " + title);
		return title;
	}

	public String getPageURL() {
		String url = driver.getCurrentUrl();
		System.out.println("page url: " + url);
		return url;
	}

	public void quitBrowser() {
		driver.quit();
	}

	public void closeBrowser() {
		driver.close();
	}

}
