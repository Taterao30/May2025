package seleniumsessions;

public class WaitConcept {

	public static void main(String[] args) {
		
		//script --sync/wait--> application
		
		//wait:
		//1. static wait: Java : Thread.sleep(15000); 15 secs pause: 2 secs => 15 secs
		//2. dynamic wait: Selenium: 15 secs: 2 secs => 13 secs will be cancelled
				//2.1: Implicitly Wait: Not Recommended
				//2.2: Explicit Wait : for a specific element with a specific condition
						//2.2.1: WebDriverWait
						//2.2.2: FluentWait
		
		
		
		//Wait(I): until();  <--- FlunetWait(C): until(){} + other methods <---- WebDriverWait(C): no methods + inherited methods
		
		//Car c = new BMW();
		
		
		

	}

}
