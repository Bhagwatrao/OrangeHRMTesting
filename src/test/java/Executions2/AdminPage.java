package Executions2;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AdminPage {
	@Test(groups = "Integration")
	public void tc_oo5() throws InterruptedException {
 		Reporter.log("I am Admin tc_oo5",true);
 		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.youtube.com/");
		Thread.sleep(4000);
		driver.close();
 	}
 	@Test(groups = "Integration")
 	public void tc_oo6() throws InterruptedException {
 		Reporter.log("I am Admin tc_oo6",true);
 		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.youtube.com/");
		Thread.sleep(4000);
		driver.close();
 	}
}
