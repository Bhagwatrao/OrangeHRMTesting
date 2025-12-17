package Executions2;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Leave {
	@Test(groups = "retesting")
	public void tc_oo7() throws InterruptedException {
 		Reporter.log("I am Leave tc_oo7",true);
 		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.spacex.com/");
		Thread.sleep(2000);
		driver.close();
 	}
 	@Test(groups = "retesting")
 	public void tc_oo8() throws InterruptedException {
 		Reporter.log("I am Leave tc_oo8",true);
 		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.spacex.com/");
		Thread.sleep(2000);
		driver.close();
 	}
}
