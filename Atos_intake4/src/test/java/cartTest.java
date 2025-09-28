import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.productPage;
import pages.cart;
import utiles.DriverMange.DriverManager;

public class cartTest {
    productPage productPage;
    cart cartPage;

    @BeforeClass
    public void setUp() {
        DriverManager.getDriver();
        productPage = new productPage();
        cartPage = new cart();
    }

    @Test(priority = 1)
    public void testAddProductAWithQuantity2() {
        productPage.navigateToProductsPage();
        productPage.addProductToCart(1, 2); // Product A is the first product
        Assert.assertTrue(productPage.isSuccessMessageDisplayed(), "Success message not displayed after adding Product A");
    }

    @Test(priority = 2)
    public void testAddProductBAndCheckCartBadge() {
        productPage.navigateToProductsPage();
        productPage.addProductToCart(2, 1); // Product B is the second product
        String badgeCount = productPage.getCartBadgeCount();
        Assert.assertEquals(badgeCount, "3", "Cart badge did not update correctly after adding Product B");
    }

    @Test(priority = 3)
    public void testCartDetails() {
        cartPage.viewCart();
        // Verify product names, quantities, prices, and total amount
        Assert.assertTrue(cartPage.isProductInCart("Product A"), "Product A not found in cart");
        Assert.assertTrue(cartPage.isProductInCart("Product B"), "Product B not found in cart");
        Assert.assertEquals(cartPage.getProductQuantityInCart(), "2", "Product A quantity is incorrect");
        // Add further assertions for price and total as needed
        Assert.assertNotNull(cartPage.getProductPriceInCart(), "Product price is null");
        Assert.assertNotNull(cartPage.getTotalPriceInCart(), "Total price is null");
    }
}

