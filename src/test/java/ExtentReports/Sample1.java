package ExtentReports;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClassPackage.BaseClass;
import Listeners.ExtentReportsForTestCase;
@Listeners(ExtentReportsForTestCase.class)
public class Sample1 extends BaseClass {      
	@Test
	  public void tc_001() {
		  WebElement username = driver.findElement(By.name("username"));
		  assertTrue(username.isEnabled());
	  }
	
	@Test(dependsOnMethods = "tc_003")
	 public void tc_002() {
		 String name = "Admin";
		  WebElement username = driver.findElement(By.name("username"));
		  username.sendKeys(name);
		  assertEquals(username.getAttribute("value"),name);
		  
	  }
	 
	 @Test
	 public void tc_003() {
		  
		  WebElement username = driver.findElement(By.name("password"));
		  assertTrue(username.isEnabled());
		  fail();
	  }
	
}
