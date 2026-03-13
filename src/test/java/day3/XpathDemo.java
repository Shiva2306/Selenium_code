package day3;

public class XpathDemo {

	public static void main(String[] args) {
		
		//Xpath - XML HTML path in DOM
		//to find address of an element in DOM
		
		//Xpath is of 2 types
		//1) Absolute Xpath - /html[1]/body[1]/div[2]/div[1]/div[1]/form[1]/fieldset[1]/div[2]/div[1]/input[1]
		//2) Relative Xpath - //tagname[@attribute='value']
		
		//1) Basic syntax - //tagname[@attribute='value']
		
		//2) Xpath with multiple attributes - //tagname[@attribute='value' and @attribute='value']
		//Example - //input[@name='firstname' and @placeholder='First Name']
		//input[@name='firstname' or @placeholder='First Name']
		
		//3) Xpath with * - we can replace tagname with *
		
		//Syntax - //*[@attribute='value']
		//Example - //*[@name='firstname' or @placeholder='First Name']
		
		//4) xpath with text()
		//Syntax - //tagname[text() = 'value']
		//Example - //a[text()='Qafox.com']
		
	   //5) //xpath with contains() - here we will provide partial text/value as well
		
		//Syntax - //tagname[contains(text(), 'value')]
		//input[contains(@name,'firstname')]
		// //a[contains(text(),'Qafox') and contains(@href,'https://tutorialsninja.com')]
		
		//6) xpath with starts with() - we can provide values with starting words
		//syntax - input[startswith(@name,'firstname')]
		//Example-  //input[starts-with(@name, 'first')]
		//Example - //a[starts-with(text(), 'Qa')]
		
		//7) xpath traversing from parent to child
		//Example - //aside//div//a[text()='Login']
		//Example - //select//option[@value='Angola']
		//Example -footer//a[text()='Terms & Conditions']
		
		//8) xpath traversing from child to immediate parent
		//Example - //input[@name='email']/parent::div
		
		//9) xpath traversing from child to grand parent
		//Example - //a[text()='Login']/ancestor::aside
		
		//10) Identifying following sibling elemnt  using 'preceding sibling'
		// Example - //input[@id='input-email']/preceding-sibling::label
		//Example - //input[@id='input-email']/preceding-sibling::label[@class='control-label']
		
		//11) Identifying preceding sibling elemnt  using 'following sibling'
		//Example - //label[@for='input-email']/following-sibling::input[@name='email']
		
		//12) Xpath using Indexing
		//Example - (//input[@class='form-control'])[2]
			

	}

}
