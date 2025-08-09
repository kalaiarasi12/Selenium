package selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver; 

public class WorkingLinks {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver =  new ChromeDriver();
driver.get("https://the-internet.herokuapp.com");
driver.findElement(By.linkText("A/B Testing")).click();
Thread.sleep(5000);
driver.navigate().back();
WebElement l = driver.findElement(By.partialLinkText("Add"));
l.click();
Thread.sleep(5000);
driver.quit();
	}

}
