package tests;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.DriverFactory;

public class CartPageTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
    }

    @Test
    public void testCartAddAndRemove() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addItemToCart("Sauce Labs Backpack");
        inventoryPage.addItemToCart("Sauce Labs Bike Light");
        inventoryPage.openCart();

        Assert.assertEquals(
                "Cart should contain 2 items after adding two products",
                2,
                cartPage.getNumberOfItems()
        );

        cartPage.removeItem("Sauce Labs Backpack");
        Assert.assertEquals(
                "Cart should contain 1 item after removing one product",
                1,
                cartPage.getNumberOfItems()
        );

    }


    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
