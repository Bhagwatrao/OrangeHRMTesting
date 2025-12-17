package Executions1;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Login {
	@Test(groups = "smoke")
 	public void tc_oo1() throws InterruptedException {
 		Reporter.log("I am Login tc_oo1",true);
 		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.close();
 	}
 	@Test(groups = "smoke")
 	public void tc_oo2() throws InterruptedException {
 		Reporter.log("I am Login tc_oo2",true);
 		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.close();
 	}
}
