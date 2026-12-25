package seleniumsessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSAlertPopUpHandling {

	public static void main(String[] args) throws InterruptedException {
		
		//JS POP UP: modal dialog
		//alert -- text with OK
		//prompt --> text field with OK/Cancel
		//confirm --> Are you sure? with OK/Cancel
		
		WebDriver driver = new ChromeDriver();//browser - chrome

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
//		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
//		
//		Thread.sleep(4000);
//		
//		Alert alert = driver.switchTo().alert(); //only for JS popups
//		
//		String text = alert.getText();
//		System.out.println(text);
		
		//alert.accept(); //click on OK button
		
		//alert.dismiss(); //cancel the alert
		
//		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
//		Thread.sleep(4000);
//		Alert alert = driver.switchTo().alert();
//		String text = alert.getText();
//		System.out.println(text);
//		//alert.accept();//click on OK button
//		alert.dismiss(); //click on cancel button
		
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(4000);
		Alert alert = driver.switchTo().alert();
		String text = alert.getText();
		System.out.println(text);		
		alert.sendKeys("admin");
		alert.accept();//click on OK button
		
		

	}

}
