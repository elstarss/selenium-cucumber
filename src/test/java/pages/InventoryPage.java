package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage {
    private WebDriver driver;
    private By productCards = By.className("inventory_item");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartContainer = By.className("shopping_cart_container");
    private By sortContainer = By.className("product_sort_container");
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addItemToCart(String itemName) {
        String xpath = "//div[text()='" + itemName + "']/ancestor::div[@class='inventory_item']//button";
        driver.findElement(By.xpath(xpath)).click();
    }


    public void removeItemFromCart(String itemName) {
        String xpath = "//div[text()='" + itemName + "']/ancestor::div[@class='inventory_item']//button";
        driver.findElement(By.xpath(xpath)).click();
    }

    public int getCartCount() {
        try {
            return Integer.parseInt(driver.findElement(cartBadge).getText());
        } catch (Exception e) {
            return 0;
        }
    }

    public int getProductCount() {
        try {
            System.out.println(driver.findElements(productCards).size());
            return driver.findElements(productCards).size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void openCart () {
        driver.findElement(cartContainer).click();
    }

    public void sortProducts (String sortOrder){
        Select dropdown = new Select(driver.findElement(sortContainer));
        dropdown.selectByVisibleText(sortOrder);
    }

    public String getProductFirstName (){
        return driver.findElements(productCards)
                .get(0)
                .findElement(By.className("inventory_item_name"))
                .getText();
    }

    public double getProductFirstPrice (){
        String priceText = driver.findElements(productCards)
                .get(0)
                .findElement(By.className("inventory_item_price"))
                .getText()
                .replace("$", "");
        return Double.parseDouble(priceText);
    }

}
