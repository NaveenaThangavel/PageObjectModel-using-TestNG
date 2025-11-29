package Sana;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLoginTest {
    
    public static void main(String[] args) throws InterruptedException, IOException {
        
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
        
        // Create Page Object
        LoginPage loginPage = new LoginPage(driver);
        
        // Test steps
        Thread.sleep(2000);
        loginPage.enterEmail("Chandru123@gmail");
        Thread.sleep(2000);
        
        loginPage.takeScreenshot("C:\\Users\\Sharmi\\Downloads\\screenshots\\img12.jpg");
        
        loginPage.enterEmail("Roshna1235");
        Thread.sleep(2000);
        loginPage.enterPassword("7tdkdkgd");
        
        String placeholder = loginPage.getEmailPlaceholder();
        System.out.println("Placeholder Text: " + placeholder);
        
        String tag = loginPage.getEmailTagName();
        System.out.println("Tag Name: " + tag);
        
        Thread.sleep(2000);
        loginPage.enterEmail("Subash");
        Thread.sleep(2000);
        loginPage.enterEmail("Govarthini");
        
        driver.quit();
    }
}


