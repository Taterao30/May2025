package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthPopUpHandle {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();//browser - chrome
		
		String username = "admin";
		String password = "admin";

		driver.get("https://"+username+":"+password+"@"+"the-internet.herokuapp.com/basic_auth");
		
		//basic auth pop up: username/password
		
	}

}
