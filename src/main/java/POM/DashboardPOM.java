package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPOM {
    
    
    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

 
    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//span[text()='Time']")
    private WebElement timeMenu;

    @FindBy(xpath = "//span[text()='Recruitment']")
    private WebElement recruitmentMenu;

    @FindBy(xpath = "//span[text()='My Info']")
    private WebElement myInfoMenu;

    @FindBy(xpath = "//span[text()='Performance']")
    private WebElement performanceMenu;

     
    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
    private WebElement userDropdown;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutBtn;

   
    @FindBy(xpath = "//p[text()='Assign Leave']")
    private WebElement assignLeave;

    @FindBy(xpath = "//p[text()='Leave List']")
    private WebElement leaveList;

    @FindBy(xpath = "//p[text()='Timesheets']")
    private WebElement timesheets;
    
    public DashboardPOM(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
 

    public boolean isDashboardDisplayed() {
        return dashboardHeader.isDisplayed();
    }

    public void clickAdmin() {
        adminMenu.click();
    }

    public void clickPIM() {
        pimMenu.click();
    }

    public void clickLeave() {
        leaveMenu.click();
    }

    public void clickMyInfo() {
        myInfoMenu.click();
    }

    public void clickAssignLeave() {
        assignLeave.click();
    }

    public void logoutFromApp() {
        userDropdown.click();
        logoutBtn.click();
    }
}
