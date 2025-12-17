package Executions1;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HomePage {
	@Test(groups = "functional")
	public void tc_oo3() throws InterruptedException {
 		Reporter.log("I am HomePage tc_oo3",true);
 		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.close();
 	}
 	@Test(groups = "functional")
 	public void tc_oo4() throws InterruptedException {
 		Reporter.log("I am HomePage  tc_oo4",true);
 		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.close();
 	}
}
