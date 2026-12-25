package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SessionIdConcept {

	public static void main(String[] args) {
		
		// quit vs close wrt sessionID (SID)

		WebDriver driver = new ChromeDriver(); // launch chrome browser
		//sid=123

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// enter url
		//sid=123
		String title = driver.getTitle(); // get the title
		//sid=123
		System.out.println("title : " + title);

		String url = driver.getCurrentUrl();// get the current url
		//sid=123
		System.out.println("url : " + url);

		//driver.quit(); // close the browser
		//sid=123
		
		//sid=null--> //NoSuchSessionException: Session ID is null. Using WebDriver after calling quit()?

		driver.close(); //close the browser
		//sid=123
		//sid=123 -- invalid
		
		driver = new ChromeDriver(); // launch chrome browser
		//sid=456
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// enter url
		//sid=456
		
		System.out.println(driver.getTitle());//sid=456
		
		//sid=123 -- invalid
		//NoSuchSessionException: invalid session id
	}

}

