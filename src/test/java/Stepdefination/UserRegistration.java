package Stepdefination;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Map;

public class UserRegistration {


    WebDriver driver;
    @Given("user is on the homepage")
public void user_is_on_the_homepage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get();
    // Write code here that turns the phrase above into concrete actions

}

    @When("user clicks on the signup or login link")
    public void user_clicks_on_the_signup_or_login_link() {
        // Write code here that turns the phrase above into concrete actions

    }

    @When("usr enters a valid name and email")
    public void usr_enters_a_valid_name_and_email(DataTable dataTable) {
        List<Map<String,String>> data = dataTable.asMaps(String.class, String.class);
        String name = data.get(0).get("name");
        String email = data.get(1).get("email");
        driver.findElement(By.name("username")).sendKeys(name);
        driver.findElement(By.name("email")).sendKeys(email);

        // Write code here that turns the phrase above into concrete actions
        // For automatic transformation, change DataTable to one of
        // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
        // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
        // Double, Byte, Short, Long, BigInteger or BigDecimal.
        //
        // For other transformations you can register a DataTableType.

    }

    @When("user clicks on the signup button")
    public void user_clicks_on_the_signup_button() {
        // Write code here that turns the phrase above into concrete actions

    }

    @Then("usr navigates to the enter account information page")
    public void usr_navigates_to_the_enter_account_information_page() {
        // Write code here that turns the phrase above into concrete actions

    }

    @When("user fills in the required details")
    public void user_fills_in_the_required_details(io.cucumber.datatable.DataTable dataTable) {
        // Write code here that turns the phrase above into concrete actions
        // For automatic transformation, change DataTable to one of
        // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
        // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
        // Double, Byte, Short, Long, BigInteger or BigDecimal.
        //
        // For other transformations you can register a DataTableType.

    }

    @When("user clicks on the create account button")
    public void user_clicks_on_the_create_account_button() {
        // Write code here that turns the phrase above into concrete actions

    }

    @Then("user should see the account creation success message")
    public void user_should_see_the_account_creation_success_message() {
        // Write code here that turns the phrase above into concrete actions

    }

}
