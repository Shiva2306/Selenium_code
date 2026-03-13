package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkboxes {

	public static void main(String[] args) throws InterruptedException {

     WebDriver driver = new ChromeDriver();
     driver.get("https://testautomationpractice.blogspot.com/");
     
     driver.manage().window().maximize();
     
     Thread.sleep(5000);
     
    WebElement sundaycheckbox = driver.findElement(By.xpath("//input[@value='sunday']"));
    
    sundaycheckbox.click();
    
   boolean chk = sundaycheckbox.isSelected(); //true
   System.out.println("The element is clicked : " + chk);
   
   boolean chk2 = sundaycheckbox.isDisplayed();
   System.out.println("The element is displayed : " + chk2);
   
   boolean chk3 = sundaycheckbox.isEnabled();
   System.out.println("The element is enabled : " + chk3);
   
   //Conditional methods - isSelected(), isDisplayed(), isEnabled()
     
     Thread.sleep(5000);

     driver.close();

	}

}
