package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPOM {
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
	
	@FindBy(xpath = "//a[@href='/web/index.php/pim/viewPimModule']")
	private WebElement PIM;
	
	public void pim() {
		PIM.click();
	}

	
	// add the employee 
	@FindBy(xpath = "//a[text()='Add Employee']")
	private WebElement add_emp;
	
	public void add_emp() {
		add_emp.click();
	}
	
	
	@FindBy(name = "firstName")
	private WebElement firstname;
	
	public void first_Name(String data) {
		firstname.sendKeys(data);
	}

	@FindBy(name = "middleName")
	private WebElement middleName;
	
	public void middle_Name(String data) {
		middleName.sendKeys(data);
	}

	@FindBy(name = "lastName")
	private WebElement lastname;
	
	public void last_Name(String data) {
		lastname.sendKeys(data);
	}
	
	@FindBy(name = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement ID ;
	
	public void ID(String data) {
		ID.sendKeys(data);
	}
	
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement save_button;
	
	public void save() {
		save_button.click();
	}

	
	@FindBy(xpath = "//button[@type='button']")
	private WebElement cancel_button;
	
	public void cancel() {
		cancel_button.click();
	}
	
 	public PimPOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}
