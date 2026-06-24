package Testng_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class Login_Demo {


    WebDriver driver;

    @BeforeClass(groups="smoke")
    @Parameters({"browser","url"})
    public void browser_setup(String browser, String url) {
        if(browser.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get(url);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        else if(browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
            driver.manage().window().maximize();
            driver.get(url);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }





    }
    @Test(groups="smoke",priority=1)
    public void enter_login_credentials(){

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");

    }

    @Test(groups="functional",priority=2)
    public void click_on_login_button(){

        driver.findElement(By.tagName("button")).click();
    }

    @AfterClass(groups="functional")
    public void teardown(){

        if(driver!=null)
        {
            driver.quit();
        }
    }







}