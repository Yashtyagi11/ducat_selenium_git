package Testng_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class Dataprovider {

    WebDriver driver;

    @BeforeClass(groups = "smoke")
    public void browser_setup() {


            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));



    }

    @Test(dataProvider = "testdata", groups = "smoke", priority = 1)
    public void enter_login_credentials(String user, String pass) {

        driver.findElement(By.name("username")).sendKeys(user);
        driver.findElement(By.name("password")).sendKeys(pass);
        driver.findElement(By.tagName("button")).click();
        //WebElement dash= driver.findElement(By.xpath("//span[.='Dashboard']"));
        // Assert.assertNotEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
       SoftAssert soft=new SoftAssert();
       //soft.assertTrue(dash.isDisplayed(),"login.feature assertion");
        soft.assertNotEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println("Login Successful");

        soft.assertAll();
    }

    @DataProvider(name="testdata")
    public Object[][] testdata() {
        return new Object[][]{
                {"admin00", "admin1238"},
                {"Admin", "admin1234"},
                {"Admin","admin123"}
        };
    }

//    @Test(groups = "functional", priority = 2)
//    public void click_on_login_button() {
//
//        driver.findElement(By.tagName("button")).click();
//    }
//
//    @AfterClass(groups = "functional")
//    public void teardown() {
//
//        if (driver != null) {
//           // driver.quit();
//        }
//    }
}
