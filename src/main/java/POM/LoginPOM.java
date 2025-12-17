package POM;

import java.awt.print.PageFormat;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOM {
     
    	@FindBy(name = "username")
    	private WebElement username;
    	
    	@FindBy(css = "Input[type='password']")
    	private WebElement password;
    	
    	@FindBy(xpath = "//button[@type='submit']")
    	private WebElement login_button;
    	
    	@FindBy(xpath = "//p[type()='Forget your password? ']")
    	private WebElement forget_password;
    	
     	
    	public LoginPOM(WebDriver driver) {
    		PageFactory.initElements(driver, this);
    	}  
    	
    	
    	public void username(String data) {
    		username.sendKeys(data);
    	}
    	
    	public void password(String data) {
    		password.sendKeys(data);
    	}
    	
    	public void login_Button() {
    		login_button.click();
    	}
    	
    	public void forget_Password(String data) {
    		forget_password.sendKeys(data);
    	}
}
