package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.DriverMange.DriverManager;
import utiles.commonHelper.ElementHelper;

public class productPage {
    WebDriver driver;

    // Locators
    By productsPageLink = By.linkText("Products");
    By searchInput = By.id("search_product");
    By searchButton = By.id("submit_search");
    By firstProduct = By.xpath("(//div[@class='productinfo text-center'])[1]");
    By viewProductLink = By.xpath("(//a[text()='View Product'])[1]");
    By productName = By.xpath("//div[@class='product-information']/h2");
    By productCategory = By.xpath("//div[@class='product-information']/p[1]");
    By productPrice = By.xpath("//div[@class='product-information']/span/span");
    By productDescription = By.xpath("//div[@class='product-information']/p[2]");
    By addToCartButton = By.xpath("(//a[text()='Add to cart'])");
    By quantityInput = By.id("quantity");
    By cartBadge = By.id("cart_badge"); // Update selector as per actual site
    By successMessage = By.xpath("//div[contains(@class,'alert-success')]");

    // Fixed constructor - removed void return type
    public productPage() {
        this.driver = DriverManager.getDriver();
    }

    public void navigateToProductsPage() {
        ElementHelper.click(driver, productsPageLink);
    }

    public void searchProduct(String product) {
        ElementHelper.sendText(driver, searchInput, product);
        ElementHelper.click(driver, searchButton);
    }

    public void viewFirstProduct() {
        ElementHelper.hoverOver(driver, firstProduct);
        ElementHelper.click(driver, viewProductLink);
    }

    public String getProductName() {
        return ElementHelper.getText(driver, productName);
    }

    public String getProductCategory() {
        return ElementHelper.getText(driver, productCategory);
    }

    public String getProductPrice() {
        return ElementHelper.getText(driver, productPrice);
    }

    public String getProductDescription() {
        return ElementHelper.getText(driver, productDescription);
    }

    public void addProductToCart(int productIndex, int quantity) {
        By product = By.xpath("(//a[text()='Add to cart'])[" + productIndex + "]");
        if (quantity > 1) {
            ElementHelper.clearAndSendText(driver, quantityInput, String.valueOf(quantity));
        }
        ElementHelper.click(driver, product);
    }

    public String getCartBadgeCount() {
        return ElementHelper.getText(driver, cartBadge);
    }

    public boolean isSuccessMessageDisplayed() {
        return ElementHelper.isElementDisplayed(driver, successMessage);
    }
}