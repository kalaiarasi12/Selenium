package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertExamp {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/alerts");
driver.manage().window().maximize();
String tit = driver.getTitle();
System.out.println(tit);
		WebElement al = driver.findElement(By.id("alertButton"));
		al.click();

		Alert albox = driver.switchTo().alert();
		Thread.sleep(3000);
		albox.accept();

		WebElement con =driver.findElement(By.id("confirmButton"));
		con.click();
		Alert conalert = driver.switchTo().alert();
		Thread.sleep(3000);
		conalert.dismiss();
		
		WebElement pro = driver.findElement(By.id("promtButton"));
		pro.click();
		Alert proalert = driver.switchTo().alert();
		proalert.sendKeys("Kal");
		proalert.accept();
	}

}
