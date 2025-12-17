package AssertionMethods;

import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;

import org.checkerframework.common.util.report.qual.ReportCall;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AssertionNull {
	@Test

	public void main() {
      ChromeDriver driver = null;
      assertNull(driver,"driver contains data ");
      Reporter.log("driver contains Null",true);
      
      
      assertNotNull(driver,"driver contains data ");
      Reporter.log("driver contains null ", true);
      
      
       
	}

}
