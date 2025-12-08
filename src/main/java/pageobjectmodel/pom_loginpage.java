package pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom_loginpage {
	//why giving webdriver driver as parameter it need to return the find elements thats why
	static public WebElement userName(WebDriver driver) {
		return driver.findElement(By.xpath("//input[@id='email']"));
        
	}
	
	static public WebElement password(WebDriver driver) {
		return driver.findElement(By.xpath("//input[@id='password']"));

	}
	static public WebElement loginButton (WebDriver driver) {
		return driver.findElement(By.xpath("//span[@x-show='!isSubmitting']"));
	}

	

	}


