package Sana;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Mainred  {
	private WebDriver driver;


		//Constructor
		public Mainred (WebDriver driver){
			this.driver=driver;
		}


	private By RedifmailIDField = By.id("login1");
	private By Password  = By.id("password");
	
	//user name
	//set
	public void RediffmailIDField(String rediffmailID) {
	} 
 public void setRediffmailIDField(String user) {
	 driver.findElement(RedifmailIDField).sendKeys(user);
 }
 //get
 private void getRedifmailIDField() {
		
	} 
 public  String getRediffmailIDField() {
	 String U = driver.findElement(RedifmailIDField).getAttribute("value");
	 return U;
 }
 //password
//set
	public void Password(String password) {
	} 
public void setpassword(String password) {
	 driver.findElement(Password).sendKeys(password);
}
//get
private void getPassword1() {
		
	} 
public  String getPassword() {
	 String U = driver.findElement(Password).getAttribute("value");
	 return U;
}

	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		Mainred l = new Mainred(driver);
		l.setRediffmailIDField("xyz123");
		//l.getRedifmailIDField();
		System.out.println("Entered User ID: " + l.getRediffmailIDField());
		l.setpassword("Wrong passwrd");
		//l.getPassword1();
		System.out.println("Entered User ID: " + l.getPassword());
		
	}
	
}

		
	