import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.productPage;
import utiles.DriverMange.DriverManager;

public class productTest {
    productPage productPage;

    @BeforeClass
    public void setUp() {
        DriverManager.getDriver();
        productPage = new productPage();
    }

    @Test(priority = 1)
    public void testBrowseProducts() {
        productPage.navigateToProductsPage();
        // Add assertion to ensure products are loaded (e.g., check for product list visibility)
        // This assumes a method isProductListVisible() exists or similar
        // Assert.assertTrue(productPage.isProductListVisible(), "Product list is not visible");
    }

    @Test(priority = 2)
    public void testSearchProduct() {
        productPage.navigateToProductsPage();
        productPage.searchProduct("T-shirt");
        // Add assertion to validate search results (e.g., check for product name in results)
        // This assumes a method isSearchResultCorrect() exists or similar
        // Assert.assertTrue(productPage.isSearchResultCorrect("T-shirt"), "Search result is incorrect");
    }

    @Test(priority = 3)
    public void testProductDetails() {
        productPage.navigateToProductsPage();
        productPage.viewFirstProduct();
        String name = productPage.getProductName();
        String category = productPage.getProductCategory();
        String price = productPage.getProductPrice();
        // Description may be optional depending on the site
        // String description = productPage.getProductDescription();
        Assert.assertNotNull(name, "Product name is null");
        Assert.assertNotNull(category, "Product category is null");
        Assert.assertNotNull(price, "Product price is null");
        // Assert.assertNotNull(description, "Product description is null");
    }
}

