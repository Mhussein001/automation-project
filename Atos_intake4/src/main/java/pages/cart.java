package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.DriverMange.DriverManager;
import utiles.commonHelper.ElementHelper;

public class cart {
    WebDriver driver;

    // Locators
    By addToCartButton = By.xpath("(//a[text()='Add to cart'])[1]");
    By continueShoppingButton = By.xpath("//button[text()='Continue Shopping']");
    By viewCartLink = By.linkText("View Cart");
    By productNameInCart = By.xpath("//td[@class='cart_description']/h4/a");
    By productPriceInCart = By.xpath("//td[@class='cart_price']/p");
    By productQuantityInCart = By.xpath("//td[@class='cart_quantity']/button");
    By totalPriceInCart = By.xpath("//td[@class='cart_total']/p");

    public cart () {
        this.driver = DriverManager.getDriver();
    }

    public void addProductToCart() {
        ElementHelper.click(driver, addToCartButton);
    }

    public void continueShopping() {
        ElementHelper.click(driver, continueShoppingButton);
    }

    public void viewCart() {
        ElementHelper.click(driver, viewCartLink);
    }

    public String getProductNameInCart() {
        return ElementHelper.getText(driver, productNameInCart);
    }

    public String getProductPriceInCart() {
        return ElementHelper.getText(driver, productPriceInCart);
    }

    public String getProductQuantityInCart() {
        return ElementHelper.getText(driver, productQuantityInCart);
    }

    public String getTotalPriceInCart() {
        return ElementHelper.getText(driver, totalPriceInCart);
    }

    public boolean isProductInCart(String productName) {
        return ElementHelper.getText(driver, productNameInCart).equalsIgnoreCase(productName);
    }
}