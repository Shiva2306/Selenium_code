package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Introduction {

	public static void main(String[] args) {
		
		//1st automation script - launch the browser
		
		WebDriver driver = new ChromeDriver();
		
		//WebDriver - Interface, it is also an api
		//ChromeDriver - Class, we can created an object for chromedriver
		//new - keyword to create an object
		//ChromeDriver() - constructor
		//driver - object reference variable
		
		//Here, Webdriver has certain methods
		//ChromeDriver will also have some methods
		//Chromedriver is child of WebDriver
		//ChromeDriver is implementing properties/methods of Webdriver Interface
		//WebDriver will have abstract methods and it will be implemented by Chromdriver
		
		//Chrome - ChromeDriver
		//Firefox - FirefoxDriver
		//MS Edge - EdgeDriver
		
		driver.get("https://www.amazon.in");
		
		//driver - java
		//get() -  webdriver
		
		

	}

}
