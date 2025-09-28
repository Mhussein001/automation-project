import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.*;
import utiles.DriverMange.DriverManager;
import utiles.datareaders.JSONReaderUtil;
import java.io.IOException;
import java.util.Iterator;

public class endTOend extends BaseTest {
    HomePage homePage;
    SigninPage signinPage;
    productPage productPage;
    cart cartPage;
    checkoutPage checkoutPage;
    ContactUsPage contactUsPage;

    @BeforeClass
    public void setUp() {
        DriverManager.getDriver();
        homePage = new HomePage();
        signinPage = new SigninPage();
        productPage = new productPage();
        cartPage = new cart();
        checkoutPage = new checkoutPage();
        contactUsPage = new ContactUsPage();
    }

    @Test(priority = 1)
    public void testE2EJourney() throws IOException {
        // Given: User is registered and logged in
        homePage.clickOnSignInUpLink();
        signinPage.EnterLoginEmail().enterLoginPassword().clickOnLoginBtn();

        // When: Browse and search for products, add two items to cart
        productPage.navigateToProductsPage();
        productPage.searchProduct("T-shirt");
        productPage.addProductToCart(1, 2); // Add Product A, quantity 2
        productPage.addProductToCart(2, 1); // Add Product B, quantity 1

        // Then: See correct product details and accurate cart totals
        cartPage.viewCart();
        Assert.assertTrue(cartPage.isProductInCart("Product A"), "Product A not found in cart");
        Assert.assertTrue(cartPage.isProductInCart("Product B"), "Product B not found in cart");
        Assert.assertNotNull(cartPage.getProductPriceInCart(), "Product price is null");
        Assert.assertNotNull(cartPage.getTotalPriceInCart(), "Total price is null");

        // When: Complete checkout by entering shipping and payment details
        checkoutPage.proceedToCheckout();
        Assert.assertNotNull(checkoutPage.getShippingAddress(), "Shipping address is not displayed");
        checkoutPage.placeOrder();
        checkoutPage.enterPaymentDetails("John Doe", "4111111111111111", "123", "12", "2028");
        checkoutPage.clickPayButton();

        // Then: Receive a confirmation message for the placed order
        String confirmation = checkoutPage.getOrderPlacedMessage();
        Assert.assertTrue(confirmation.contains("Congratulations! Your order has been confirmed!"), "Order confirmation message not found");

        // When: Submit a query via the Contact Us form
        Iterator<Object[]> data = JSONReaderUtil.readJson("src/test/resources/ContactUsTestData.json");
        if (data.hasNext()) {
            Object[] entry = data.next();
            String name = entry[0].toString();
            String email = entry[1].toString();
            String subject = entry[2].toString();
            String message = entry[3].toString();
            contactUsPage.openContactUsPage();
            contactUsPage.fillContactForm(name, email, subject, message);
            contactUsPage.submitForm();
            // Then: Get confirmation of the support query
            Assert.assertTrue(contactUsPage.isSuccessMessageDisplayed(), "Support query confirmation not displayed");
        }

        // When: Log out and attempt to return to the account page
        // (Assume there is a logout method and a way to check redirection)
        // homePage.logout();
        // homePage.goToAccountPage();
        // Then: Be redirected to the Login page after logout
        // Assert.assertTrue(homePage.isOnLoginPage(), "User was not redirected to Login page after logout");
    }
}

