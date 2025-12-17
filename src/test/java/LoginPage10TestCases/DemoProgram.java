package LoginPage10TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class DemoProgram {
 public static void main(String[] args) throws InterruptedException {
	 
  ChromeDriver driver = new ChromeDriver();
  driver.manage().window().maximize();
  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
  Thread.sleep(2000);
  
  driver.findElement(By.name("username")).sendKeys("Admin");
  driver.findElement(By.name("password")).sendKeys("admin123");
  driver.findElement(By.xpath("//button[@type='submit']")).click();
  
  
 
    Thread.sleep(2000);
  
  driver.findElement(By.xpath("//p[text()='Timesheets']")).click();
  
  Thread.sleep(2000);
  
//  driver.findElement(
//		    By.xpath("//button[normalize-space()='Add']")
//		).click();
//
//
//Thread.sleep(2000);
//  
//driver.findElement(
//	    By.xpath("//div[@role='option']//span[text()='Admin']")
//	).click();
//Thread.sleep(2000);
  
  driver.quit();
 
 }
}
