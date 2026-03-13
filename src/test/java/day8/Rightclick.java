package day8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Rightclick {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		WebElement rc = driver.findElement(By.xpath("//span[text()='right click me']"));
		
		Actions act3= new Actions(driver);
		act3.contextClick(rc).build().perform();

	}

}
