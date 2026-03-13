package day8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mousehover {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		
		WebElement hover = driver.findElement(By.linkText("Electronics"));
		
		//Actions class
		Actions act =new Actions(driver);
		act.moveToElement(hover).build().perform();

	}

}
