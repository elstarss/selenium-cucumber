package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.InventoryPage;
import utils.DriverFactory;

public class InventorySteps {
    private WebDriver driver = DriverFactory.getDriver();
    private InventoryPage inventoryPage = new InventoryPage(driver);

    @When("I am on the inventory page")
    public void i_am_on_the_inventory_page() {
        Assert.assertTrue(
                "User is not on the inventory page",
                driver.getCurrentUrl().contains("inventory")
        );
    }

    @Then("I should see a list of products")
    public void i_should_see_a_list_of_products() {
        System.out.println(inventoryPage.getProductCount());
        Assert.assertTrue(
                "No products were found on the inventory page",
                inventoryPage.getProductCount() > 0
        );
    }

    @When("I add {string} to the cart")
    public void i_add_to_the_cart(String itemName) {
        inventoryPage.addItemToCart(itemName);
    }

    @Then("the cart badge should show {int}")
    public void the_cart_badge_should_show(int expectedCount) {
        Assert.assertEquals(
                expectedCount,
                inventoryPage.getCartCount()
        );
    }

    @When("I open the cart")
    public void i_open_the_cart() {
        inventoryPage.openCart();
    }

    @Then("I should be on the cart page")
    public void i_should_be_on_the_cart_page() {
        Assert.assertTrue(
                "User is not on the cart page",
                driver.getCurrentUrl().contains("cart")
        );
    }

    @When("I sort products by {string}")
    public void sort_products_by(String sortOrder){
        inventoryPage.sortProducts(sortOrder);
    }

    @Then("the first product should be {string}")
    public void first_product_should_be(String expectedName){
        Assert.assertEquals(expectedName, inventoryPage.getProductFirstName());
    }

    @Then("the first product price should be {double}")
    public void first_product_price_should_be(double expectedPrice){
        Assert.assertEquals(expectedPrice, inventoryPage.getProductFirstPrice(), 0.01);
    }

}
