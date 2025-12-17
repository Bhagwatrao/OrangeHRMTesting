package DataProviderAnnotations;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderAnnotations {
    
	
    @DataProvider(name = "user")
    public Object[][] sender() throws Exception {
        
        FileInputStream fis = new FileInputStream("C:\\Users\\Siral\\OneDrive\\Desktop\\username\\username.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");
        
        int row = sh.getPhysicalNumberOfRows();
        int colom = sh.getRow(0).getPhysicalNumberOfCells();
        
        Object[][] obj = new Object[row][colom];
        
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < colom; j++) {
                obj[i][j] = sh.getRow(i).getCell(j).toString();
            }
        }
        return obj;
    }
    
    @Test(dataProvider = "user")
    public void revive(String username) throws InterruptedException {
        
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        
        driver.findElement(By.name("username")).sendKeys(username);
        Thread.sleep(3000);
        
        driver.close();
        Thread.sleep(2000);
    }
}
