package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.DriverMange.DriverManager;
import utiles.commonHelper.ElementHelper;

public class checkoutPage {
    WebDriver driver;

    // Locators
    By proceedToCheckoutButton = By.xpath("//a[text()='Proceed To Checkout']");
    By placeOrderButton = By.xpath("//a[text()='Place Order']");
    By nameOnCardInput = By.name("name_on_card");
    By cardNumberInput = By.name("card_number");
    By cvcInput = By.name("cvc");
    By expiryMonthInput = By.name("expiry_month");
    By expiryYearInput = By.name("expiry_year");
    By payButton = By.id("submit");
    By orderPlacedMessage = By.xpath("//p[text()='Congratulations! Your order has been confirmed!']");
    By shippingAddress = By.xpath("//ul[@id='address_delivery']//li"); // Update as per actual DOM
    By orderCommentInput = By.name("message"); // Update as per actual DOM

    public void CheckoutPage() {
        this.driver = DriverManager.getDriver();
    }

    public void proceedToCheckout() {
        ElementHelper.click(driver, proceedToCheckoutButton);
    }

    public void placeOrder() {
        ElementHelper.click(driver, placeOrderButton);
    }

    public void enterPaymentDetails(String nameOnCard, String cardNumber, String cvc, String expiryMonth, String expiryYear) {
        ElementHelper.sendText(driver, nameOnCardInput, nameOnCard);
        ElementHelper.sendText(driver, cardNumberInput, cardNumber);
        ElementHelper.sendText(driver, cvcInput, cvc);
        ElementHelper.sendText(driver, expiryMonthInput, expiryMonth);
        ElementHelper.sendText(driver, expiryYearInput, expiryYear);
    }

    public void clickPayButton() {
        ElementHelper.click(driver, payButton);
    }

    public String getOrderPlacedMessage() {
        return ElementHelper.getText(driver, orderPlacedMessage);
    }

    public String getShippingAddress() {
        return ElementHelper.getText(driver, shippingAddress);
    }

    public void enterOrderComment(String comment) {
        ElementHelper.sendText(driver, orderCommentInput, comment);
    }
}
