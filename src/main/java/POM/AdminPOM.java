package POM;

import javax.xml.xpath.XPath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPOM {
	
  	@FindBy(name = "username")
	private WebElement username;
  	
  	public void username(String data) {
		username.sendKeys(data);
	}
	
	@FindBy(css = "Input[type='password']")
	private WebElement password;
	
	public void password(String data) {
		password.sendKeys(data);
	}
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement login_button;
	
	public void login_Button() {
		login_button.click();
	}
	
   // this is the adding the admin inside the data server 
	
 	@FindBy(xpath = "//a[@href='/web/index.php/admin/viewAdminModule']")
	private WebElement add_admin;

	 public void admin() {
		 add_admin.click();
	 }
 	
 	// in this first select the admin or other user role 
 	@FindBy(xpath = "//button[normalize-space()='Add']")
 	private WebElement add;
 	
 	public void add() {
 		add.click();
 	}
 	
 	// enter the name of  the  user 
 	@FindBy(xpath = "//div[@role='option']//span[text()='Admin']")
 	private WebElement select_drop1;
 	
 	public void drop1() {
		 select_drop1.click();
	 }
 	
 	// another drop down options 
 	@FindBy(xpath = "//div[@role='option']//span[text()='Admin']")
 	private WebElement select_drop2;
 	
 	 public void drop2() {
		 select_drop2.click();
	 }
 	
 	// user name locator 
 	@FindBy(xpath = "//input[@autocomplete='off'][1]")
 	private WebElement username_admin;
 	
 	 public void  username_admin(String data) {
		 username_admin.sendKeys(data);
	 }
 	
 	// for password 1 
 	@FindBy(css = "Input[type='password']")
	private WebElement password_admin;
 	
 	 public void  password1(String data) {
		 password_admin.sendKeys(data);
	 }
 	
 	// for conform password 
 	@FindBy(css = "Input[type='password']")
	private WebElement password_conform;
 	
 	 public void  password2(String data) {
		 password_conform.sendKeys(data);
	 }
 	
 	// click on the button save button 
 	@FindBy(xpath = "//button[@type='submit']")
	private WebElement save_button;
 	
 	 public void save_button() {
		 save_button.click();
	 }
 	
 	// click on the cancel button 
 	@FindBy(xpath = "//button[@type='button']")
	private WebElement cancle_button; 
 	
 	public void cancle_button() {
		 cancle_button.click();
	 }
 	
 	
 	// constructor 
 	public AdminPOM(WebDriver driver) {
 		PageFactory.initElements(driver, this);
 	}
 	
}
