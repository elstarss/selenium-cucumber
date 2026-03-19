package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {
    private WebDriver driver = DriverFactory.getDriver();
    private LoginPage loginPage = new LoginPage(driver);

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage.open();
    }

    @Given("I am logged in as {string} with password {string}")
    public void i_am_logged_in_as_with_password(String username, String password) {
        loginPage.open();
        loginPage.login(username, password);

        // Optional: assert login succeeded
        Assert.assertTrue(
                "User was not redirected after login",
                driver.getCurrentUrl().contains("inventory")
        );
    }

    @When("I log in with username {string} and password {string}")
    public void i_log_in_with_username_and_password(String username, String password){
        loginPage.login(username, password);
    }
    @Then("I should be directed to the inventory page")
    public void i_should_be_redirected_to_the_inventory_page() {
        Assert.assertTrue(
                "User was not redirected to the inventory page",
                driver.getCurrentUrl().contains("inventory")
        );
    }
    @Then("I should see the error message {string}")
    public void i_should_see_the_error_message(String expectedMessage) {
        Assert.assertEquals(
                expectedMessage,
                loginPage.getErrorMessage()
        );
    }

}
