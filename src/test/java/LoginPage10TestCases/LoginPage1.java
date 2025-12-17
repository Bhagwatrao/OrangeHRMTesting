package LoginPage10TestCases;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage1 {

    public WebDriver driver;
    public String baseURL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    // Constructor
    public LoginPage1() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get(baseURL);
    }

    // Logout method (common for all child classes)
    public void logout() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/logout");
    }

    // Close browser
    public void closeBrowser() {
        driver.quit();
    }
}
