package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginPageTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testSuccessfulLogin() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test
    public void testIncorrectPassword() {
        loginPage.open();
        loginPage.login("standard_user", "wrong_password");
        Assert.assertEquals(
                "Epic sadface: Username and password do not match any user in this service",
                loginPage.getErrorMessage()
        );
    }

    @Test
    public void testIncorrectUsername() {
        loginPage.open();
        loginPage.login("not_a_user", "wrong_password");
        Assert.assertEquals(
                "Epic sadface: Username and password do not match any user in this service",
                loginPage.getErrorMessage()
        );
    }

    @Test
    public void testMissingPassword() {
        loginPage.open();
        loginPage.login("standard_user", "");
        Assert.assertEquals(
                "Epic sadface: Password is required",
                loginPage.getErrorMessage()
        );
    }

    @Test
    public void testMissingUsername() {
        loginPage.open();
        loginPage.login("", "secret_sauce");
        Assert.assertEquals(
                "Epic sadface: Username is required",
                loginPage.getErrorMessage()
        );
    }

    @Test
    public void lockedOutUser() {
        loginPage.open();
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertEquals(
                "Epic sadface: Sorry, this user has been locked out.",
                loginPage.getErrorMessage()
        );
    }




    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}