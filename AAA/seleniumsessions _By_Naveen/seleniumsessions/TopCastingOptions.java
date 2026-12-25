package seleniumsessions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TopCastingOptions {

	public static void main(String[] args) {
		
		//1. CD = new CD: valid - not recommended
		// FD = new FD
//		ChromeDriver driver = new ChromeDriver();//chrome
//		FirefoxDriver driver1 = new FirefoxDriver();//firefox
		
		//valid -  recommended: local
		//2. WD d = new CD(); //local browsers - execution
//		WebDriver driver = new ChromeDriver();
//		driver = new FirefoxDriver();
//		driver = new EdgeDriver();
		
		//valid - not recommended
		//3. ChromiumDriver d = new CD/ED(); //only chrome/edge
		//ChromiumDriver driver = new ChromeDriver();
		//driver = new EdgeDriver();
		//driver = new FirefoxDriver();//NA
		
		//valid -  recommended: remote
		//4. WD d = new RWD(); //grid -- run tcs on remote machine: server, docker, VM, cloud (aws), LT, BS
		//remote execution
		//WebDriver driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		//valid - not recommended
		//5. SC d = new CD();
		//SearchContext driver = new ChromeDriver();
		
		//6. //valid - not recommended
		//SearchContext driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		//valid -  recommended: local
		//7. RWD d = new CD : local
//		RemoteWebDriver driver = new ChromeDriver();
//		driver = new FirefoxDriver();
//		driver = new EdgeDriver();

	}

}
