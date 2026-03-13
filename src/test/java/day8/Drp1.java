package day8;


import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;




public class Drp1 {



public static void main(String[] args) throws InterruptedException {

// TODO Auto-generated method stub

//System.setProperty("webdriver.chrome.driver", "C://work//chromedriver.exe");

WebDriver driver =new ChromeDriver();

driver.get("https://rahulshettyacademy.com/dropdownsPractise/"); //URL in the browser

//  //a[@value='MAA']  - Xpath for chennai


//  //a[@value='BLR']
Thread.sleep(8000);

//By.xpath("//div[@data-testid='to-testID-origin']//input[@type='text']")
//driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();

//driver.findElement(By.xpath("//div[@data-testid='to-testID-origin']//input[@type='text']")).click();

driver.findElement(By.xpath("//a[@value='BLR']")).click();

//driver.findElement(By.xpath("//div[normalize-space()='Kempegowda International Airport']")).click();


Thread.sleep(2000);
//By.xpath("//div[normalize-space()='Chennai International Airport']")

//driver.findElement(By.xpath("//div[normalize-space()='Chennai International Airport']")).click();

driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();

//driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();



//driver.findElement(By.cssSelector(".ui-state-default.ui-state-highlight.ui-state-active")).click();


}





}


