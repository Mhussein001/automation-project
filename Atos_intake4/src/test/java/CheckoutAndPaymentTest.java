import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.checkoutPage;
import utiles.DriverMange.DriverManager;

public class CheckoutAndPaymentTest {
    checkoutPage checkoutPage;

    @BeforeClass
    public void setUp() {
        DriverManager.getDriver();
        checkoutPage = new checkoutPage();
    }

    @Test(priority = 1)
    public void testProceedToCheckoutAndReviewShippingAddress() {
        checkoutPage.proceedToCheckout();
        String shippingAddress = checkoutPage.getShippingAddress();
        Assert.assertNotNull(shippingAddress, "Shipping address is not displayed");
        // Optionally, assert specific address details
    }

    @Test(priority = 2)
    public void testAddOrderComment() {
        checkoutPage.enterOrderComment("Please deliver between 9am-5pm.");
        // Optionally, assert comment is entered if UI feedback exists
    }

    @Test(priority = 3)
    public void testEnterPaymentDetailsAndConfirmOrder() {
        checkoutPage.placeOrder();
        checkoutPage.enterPaymentDetails("John Doe", "4111111111111111", "123", "12", "2028");
        checkoutPage.clickPayButton();
        String confirmation = checkoutPage.getOrderPlacedMessage();
        Assert.assertTrue(confirmation.contains("Congratulations! Your order has been confirmed!"), "Order confirmation message not found");
    }
}

