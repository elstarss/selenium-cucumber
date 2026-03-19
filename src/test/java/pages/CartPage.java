package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;
    private By cartItems = By.className("cart_item");
    private By checkoutButton = By.id("checkout");
    private By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getNumberOfItems() {
        return driver.findElements(cartItems).size();
    }

    public void removeItem(String itemName) {
        String xpath = "//div[text()='" + itemName + "']/ancestor::div[@class='cart_item']//button";
        driver.findElement(By.xpath(xpath)).click();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShoppingButton).click();
    }

}
