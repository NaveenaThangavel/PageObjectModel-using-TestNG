package pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class update_loginpage {
	
	static public WebElement Openupdateprofile (WebDriver driver) {
		return driver.findElement(By.xpath("//a[contains(., 'Profile')]"));
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
