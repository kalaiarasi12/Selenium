package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class OpenChrome {

	public static void main(String[] args) {
		// open chrome
		// Google homepage
	//	System.setProperty("webdriver.gecko.driver", "C:\\Users\\dell\\Downloads\\geckodriver-v0.36.0-win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.co.in");
		}
	
}
