package AssertionMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCaseOne {

	
		public static void main(String[] args, Object expected_url) {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			String actual_url = driver.getCurrentUrl();
			System.out.println("current_url : "+actual_url);
			if(expected_url.equals(actual_url)){
				System.out.println("I am in my targeted Url");
				System.out.println("Ready to do action");
				driver.findElement(By.className("ico-login")).click();
				driver.findElement(By.id("Email")).sendKeys("Vivek123@gmail.com");
				driver.findElement(By.id("Password")).sendKeys("Admin@123");
				driver.findElement(By.id("RememberMe")).click();
				driver.findElement(By.className("button-1 login-button")).click();
			}
			else {
				System.out.println("I am not in my targeted Url");
				System.out.println("I am finding defect");
			}
			
		}
		 

	}


