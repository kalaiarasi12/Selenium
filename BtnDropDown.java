package selenium;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class BtnDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://www.selenium.dev/selenium/web/web-form.html");
WebElement pos = driver.findElement(By.className("btn"));
Point loc = pos.getLocation();
int x = loc.getX();
int y =loc.getY();
System.out.println("X" + x + " Y" + y); //Position

Dimension s = pos.getSize();
System.out.println("SIZE" + s); // size

WebElement cl = driver.findElement(By.className("form-control"));
String color = cl.getCssValue("color");
String background = cl.getCssValue("background-color");
System.out.println("Text Color: " + color);
System.out.println("Background Color: " + background);

WebElement sel = driver.findElement(By.name("my-select"));
Select s1 = new Select(sel);
s1.selectByIndex(1);
s1.selectByValue("2");

List<WebElement> listopt = s1.getOptions();
int num = listopt.size();
System.out.println("Number of items"+ num);




	}

}
