package Sana;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonmain  {
	
		
	
public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver();
driver = new ChromeDriver();
	
	driver.manage().deleteAllCookies();
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
	
	
	Amazonlogin  f1 = new Amazonlogin(driver);
	f1.openbrowser();
	f1.click("poco mobile");
	f1.a();
	
}
}



