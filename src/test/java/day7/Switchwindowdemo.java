package day7;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Switchwindowdemo {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		
		driver.manage().window().maximize();
		
		Thread.sleep(5000); //it will wait for 5 seconds
		
		WebElement ele = driver.findElement(By.linkText("Elemental Selenium"));
		ele.click();
		
		Thread.sleep(5000); //it will wait for 5 seconds
		
		//Set<String> ids = driver.getWindowHandles();
		//System.out.println(ids);
		
		//String id = driver.getWindowHandle();
		//System.out.println(id);
		
		//getWindowHandle() vs getWindowHandles()
		//getwindowshandles get windowids of all all windows available, its return type is Set of string
		//getwindowhandle will get the window id where driver is currently focused, its return type is string

		
		Set<String> ids = driver.getWindowHandles();
		//Set follows
		
		List<String> id = new ArrayList(ids);
		String parentwindow = id.get(0);
		String childwindow = id.get(1);
		
		driver.switchTo().window(childwindow);
		
		driver.findElement(By.linkText("Tips")).click();
		Thread.sleep(5000);
		
		driver.switchTo().window(parentwindow);
		
		driver.findElement(By.id("username")).sendKeys("kumar");
		
		
		
		
		

	}

}

