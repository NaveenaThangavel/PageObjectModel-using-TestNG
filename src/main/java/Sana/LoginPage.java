package Sana;

import java.io.IOException;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File;

public class LoginPage extends Amazonbase {
	    
	    // Locators
	    private By emailInput = By.id("email");
	    private By passwordInput = By.id("pass");
	    private By loginButton = By.name("login");
	    
	    // Constructor
	    public LoginPage(WebDriver driver) {
	        super(driver);
	    }
	    
	    // Actions
	    public void enterEmail(String email) {
	        WebElement emailField = driver.findElement(emailInput);
	        emailField.clear();
	        emailField.sendKeys(email);
	    }
	    
	    public void enterPassword(String password) {
	        WebElement passwordField = driver.findElement(passwordInput);
	        passwordField.clear();
	        passwordField.sendKeys(password);
	    }
	    
	    public void clickLogin() {
	        driver.findElement(loginButton).click();
	    }
	    
	    public void takeScreenshot(String path) throws IOException {
	        TakesScreenshot tk = (TakesScreenshot) driver;
	        File src = tk.getScreenshotAs(OutputType.FILE);
	        File dest = new File(path);
	        FileHandler.copy(src, dest);
	    }
	    
	    public String getEmailPlaceholder() {
	        return driver.findElement(emailInput).getAttribute("placeholder");
	    }
	    
	    public String getEmailTagName() {
	        return driver.findElement(emailInput).getTagName();
	    }
	}

}
