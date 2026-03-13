package day5;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Switchwindows {

	public static void main(String[] args) throws InterruptedException {
		
		  WebDriver driver = new ChromeDriver();
		     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		     
		     Thread.sleep(5000);
		     
		     driver.manage().window().maximize();
		     
		   
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		   
		   driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		   
		   //driver.findElement(By.xpath("//button[text()='Contact Sales']")).click();

		   //Set - HASHSET - Hashing technique
		   Set<String> windowsids = driver.getWindowHandles();
		   
		  // System.out.println(windowsids);
		   
		   //List - Indexing Technique
		   
		  List<String> windowid = new ArrayList(windowsids);
		  
		 String parentid = windowid.get(0);
	     String childid = windowid.get(1);
	     
	     driver.switchTo().window(childid);
	     
	     driver.findElement(By.xpath("//button[text()='Contact Sales']")).click();
	     
	     Thread.sleep(5000);
	     
	     driver.switchTo().window(parentid);
	     
	     driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");  
		   
	}

}
