package day8;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		WebElement drp = driver.findElement(By.id("dropdown-class-example"));
		
		//Select class is used to perform dropdown operations
		
		Select s = new Select(drp);
		//s.selectByIndex(1);
		//s.selectByValue("option1");
		
		//s.selectByVisibleText("Option3");
		
		List<WebElement> all = s.getOptions();
		
		System.out.println("the total dropdowns are :" + all.size());
 
	}

}
