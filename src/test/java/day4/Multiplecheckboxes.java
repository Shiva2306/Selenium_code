package day4;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiplecheckboxes {

	public static void main(String[] args) throws InterruptedException {
		
		  WebDriver driver = new ChromeDriver();
		     driver.get("https://testautomationpractice.blogspot.com/");
		     
		     driver.manage().window().maximize();
		     
		     Thread.sleep(5000);
		     
//		     driver.findElement(By.xpath("//input[@value='sunday']")).click();
//		     
//		     driver.findElement(By.xpath("//input[@type='checkbox' and @value='sunday']")).click();
//		     
//		     driver.findElement(By.id("tuesday")).click();
		     
		     
		     List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		     
		     System.out.println("the size of checkboxes : " + checkboxes.size()); //7
		     
		     //For loop
		    /* for(int i=0; i<checkboxes.size(); i++)  //i=0; i<=7-1; i++
		     {
		    	 checkboxes.get(i).click();
		     } */
		     
		     
		     //Enhanced for loop - to click all elements
		     
//		     for(WebElement ck:checkboxes)
//		     {
//		    	 ck.click();
//		     }
//		     
		     
		     //to click random elements
//		     for(int i=0; i<checkboxes.size()-3; i++)  //i=0; i<4; i++ -> index 0, 1, 2, 3
//		     {
//		    	 checkboxes.get(i).click();
//		     }
		     
//		     for(int i=3; i<checkboxes.size(); i++)  //i=3; i<7 - index 3,4,5,6
//		     {
//		    	 checkboxes.get(i).click();
//		     }
		     
		     
		     for(int i=0; i<checkboxes.size(); i++)  //index = 0, 2, 4
		     {
		    	 if(i==0 || i==2 ||i==4)
		    	 {
		    	 checkboxes.get(i).click(); //sunday, tuesday, thursday
		    	 }
		     }
		     
		     
		     
	}

}
