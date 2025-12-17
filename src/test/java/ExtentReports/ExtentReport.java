package ExtentReports;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReport {
	@Test
   public void login() throws InterruptedException {
		// ExtentSparkRepots 
	   ExtentSparkReporter spark = new ExtentSparkReporter("C:\\Users\\Siral\\eclipse-workspace\\com.crm.testNg\\src\\test\\resources\\output\\sample.html");
	   // configuration 
	   
	   spark.config().setDocumentTitle("OrangeHRM");
	   spark.config().setReportName("Manikandan");
	   spark.config().setTheme(Theme.DARK);
	   
	   ExtentReports report = new ExtentReports();
	   // set system configuration 
	   
	   report.setSystemInfo("System Brand", "HP");
	   report.setSystemInfo("OS", "windows-11");
	   report.setSystemInfo("Browser", "Chrome-111");
	   // attach spark to report 
	   report.attachReporter(spark);
	   //create test caases and attach  the details 
	   
	   ExtentTest test =  report.createTest("login");
	   WebDriver driver = new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	   Thread.sleep(3000);
	   WebElement username = driver.findElement(By.name("username"));
	   assertTrue(username.isEnabled());
	   test.log(Status.INFO, "username testfield is passed");
	   
	   // push all the details 
	   report.flush();      
   }
}
