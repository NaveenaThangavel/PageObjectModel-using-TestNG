package Sana;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonlogin extends Amzonlogin2 {
	
	private By searchBar = By.xpath("//button[@type='submit']");
	
	public Amazonlogin(WebDriver driver) {
		super(driver);
		 
	
	}

	//open browser-function-1
	public void openbrowser() {
	try {
		}
	catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
	
	//Click operation-function-2
	public void click(String po) {
		try {
		driver.findElement(searchBar).click();
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys(po);
		String poco = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).getAttribute("value");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
			 System.out.println("Entered product name: " + poco);
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}	

	}}



