package HelperMethods;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class enabldExample {
    
    @Test
    public void csk() throws InterruptedException {
        Reporter.log("I am Admin tc_005", true);
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.mumbaiindians.com/");
        Thread.sleep(4000);
        driver.close();
    }

    @Test
    public void mi() throws InterruptedException {
        Reporter.log("I am Admin tc_006", true);
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.chennaisuperkings.com/");
        Thread.sleep(4000);
        driver.close();
    }

    @Test(enabled = false)
    public void rcb() throws InterruptedException {
        Reporter.log("I am Admin tc_007", true);
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.royalchallengers.com/");
        Thread.sleep(4000);
        driver.close();
    }
}
