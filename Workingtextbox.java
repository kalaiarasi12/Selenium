package selenium;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.chrome.*;
 
public class Workingtextbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://www.selenium.dev/selenium/web/web-form.html");

WebElement username =  driver.findElement(By.id("my-text-id"));
username.sendKeys("Kalaiarasi");

WebElement dis = driver.findElement(By.name("my-readonly"));
dis.sendKeys("Hello");

WebElement cl = driver.findElement(By.className("dummy"));
String vl = cl.getAttribute("value");
	}

}
