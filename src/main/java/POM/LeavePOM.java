package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePOM {
    
    @FindBy(xpath = "//h5[text()='Leave List']")
    private WebElement leaveListHeader;

     
    @FindBy(xpath = "(//input[@placeholder='yyyy-mm-dd'])[1]")
    private WebElement fromDate;

    @FindBy(xpath = "(//input[@placeholder='yyyy-mm-dd'])[2]")
    private WebElement toDate;

    
    @FindBy(xpath = "//label[text()='Show Leave with Status']/following::div[contains(@class,'oxd-select-text')][1]")
    private WebElement statusDropdown;

    @FindBy(xpath = "//label[text()='Leave Type']/following::div[contains(@class,'oxd-select-text')][1]")
    private WebElement leaveTypeDropdown;

    @FindBy(xpath = "//label[text()='Sub Unit']/following::div[contains(@class,'oxd-select-text')][1]")
    private WebElement subUnitDropdown;

    
    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeName;

   
    @FindBy(xpath = "//input[@type='checkbox']/following-sibling::span")
    private WebElement includePastEmployeeToggle;

   
    @FindBy(xpath = "//button[text()=' Search ']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[text()=' Reset ']")
    private WebElement resetButton;
    
    
    public LeavePOM(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

 
    public boolean isLeaveListPageDisplayed() {
        return leaveListHeader.isDisplayed();
    }

    public void enterFromDate(String date) {
        fromDate.clear();
        fromDate.sendKeys(date);
    }

    public void enterToDate(String date) {
        toDate.clear();
        toDate.sendKeys(date);
    }

    public void enterEmployeeName(String name) {
        employeeName.sendKeys(name);
    }

    public void clickStatusDropdown() {
        statusDropdown.click();
    }

    public void clickLeaveTypeDropdown() {
        leaveTypeDropdown.click();
    }

    public void clickSubUnitDropdown() {
        subUnitDropdown.click();
    }

    public void clickSearch() {
        searchButton.click();
    }

    public void clickReset() {
        resetButton.click();
    }
}
