package day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagnameDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver(); //Launch the browser
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login"); //Launch the application
		
		driver.manage().window().maximize(); //Maximize the browser window
		
		Thread.sleep(5000);
		
		List<WebElement> alllinks = driver.findElements(By.tagName("a"));
		System.out.println("The total links are: " + alllinks.size());

		Thread.sleep(5000);

		
		driver.close();
	}

}
