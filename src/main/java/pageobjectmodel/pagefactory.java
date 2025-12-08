package pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class pagefactory {
	//we can use any of this findby method 
	
	//@FindBy(how=How.NAME,using ="userName")
	@FindBy(xpath="//input[@id='email')")
	static public WebElement userName;
	
	//@FindBy(name="password")
	@FindBy (xpath="//input[@id='password')")
	static public WebElement password;
	
	@FindBy(xpath="//input[@id='email')/button")
	static public WebElement loginButton;

	public static void main(String[] args) {
		

	}

}
