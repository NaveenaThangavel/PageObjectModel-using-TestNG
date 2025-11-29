package TestNG;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TestNG01 extends Mainmethod {
	
	@Test (priority=4)
	public void checklogo() {
		boolean  logo=	driver.findElement(By.id("nav-logo-sprites")).isDisplayed();
		System.out.println("logo displayed:" + logo);
		
	}
	
		
	
	@Test (dependsOnMethods = "checklogo") 
			//enabled=false)
	public void dropdownoperations() {
		WebElement dropdown1=driver.findElement(By.xpath("//select[\"@searchDropdownDescription\"][1]"));
	
		dropdown1.click();
	Select select =new Select(dropdown1);
	select.selectByIndex(3);
	}
	
	@Test()
	public void file(){
	File f= new File("C:\\Users\\HP\\eclipse-workspace\\Setred\\Bfile");
	boolean i= f.canRead();
	System.out.println("i");
	
	
	}
}

