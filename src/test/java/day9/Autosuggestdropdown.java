package day9;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestdropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		driver.findElement(By.id("autosuggest")).sendKeys("Ind");
		
		//driver.findElement(By.id("ui-id-259")).click();
		
		List<WebElement> dropdowns = driver.findElements(By.xpath("//li[@class='ui-menu-item']"));
		

		for(WebElement drp:dropdowns)
		{
			if(drp.getText().equalsIgnoreCase("India"))
			{
				drp.click();
				break;
			}
		
		
		}
	}
}
