package Stepdefination;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.time.Duration;

public class Loginsteps {
    WebDriver driver;
    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("user go to login page")
    public void user_go_to_login_page() {
       // driver = new ChromeDriver();
        //driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //write code here that turns the phrase above in to concrete actions
    }
    @When("enter correct login credentials")
    public void enter_correct_login_credentials() {
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
    }
    @And("press the enter button")
    public void press_the_enter_button() throws AWTException {
        Robot robo=new Robot();
        robo.keyPress(KeyEvent.VK_ENTER);

    }
    @Then("user should login successfully")
    public void user_should_login_successfully() {
        Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
    }
    @And("profile pic appears")
    public void profile_pic_appears() {
        System.out.println("hello");
    }

}
