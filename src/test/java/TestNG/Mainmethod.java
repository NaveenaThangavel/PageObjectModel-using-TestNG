package TestNG;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.TestInstance;

public class Mainmethod {
 WebDriver driver;
 @FindBy(id ="nav-link-accountList-nav-line-1")
 private WebElement signinfield;

@BeforeClass
    public void openbrowser() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	System.out.println(" Browser launched and Amazon page opened successfully");
	//driver.findElement(By.className("button-text")).click();	
}

@Test (priority=1, enabled=false)
public void signin1(){
	signinfield.click();
	//driver.findElement(By.id("nav-link-accountList-nav-line-1")).click();
	
WebElement email= driver.findElement(By.id("ap_email_login"));
email.sendKeys("9003312936");
driver.findElement(By.xpath("//input[@class='a-button-input']")).click();
WebElement password = driver.findElement(By.xpath("//input[@id=\'ap_password\']"));
password.sendKeys("Shyanthra11@");
driver.findElement(By.xpath("//input[@id=\'signInSubmit\']")).click();
	
}
			
   @Test (priority=2)
   public void searchbar(){
		 WebElement searchtext= driver.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));
	    searchtext.sendKeys("poco m6 pro 5g mobile"+Keys.ENTER);
		System.out.println("Enter the serach text:"+searchtext);
		String oldwindow=driver.getWindowHandle();
		driver.findElement(By.partialLinkText("POCO M6 Pro 5G")).click();
		Set <String> newwindow=driver.getWindowHandles();
		for (String new1 : newwindow) {
			driver.switchTo().window(new1);
			driver.switchTo().window(oldwindow); 
			
		}
		
}
	@Test (priority=3)
	public void buttonoperation() {
		WebElement newrelease=driver.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[7]/div/a"));
		newrelease.click();
		
		
		
	}
	
}


