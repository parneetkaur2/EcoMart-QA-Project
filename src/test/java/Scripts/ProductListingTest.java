package Scripts;

import Pages.ProductListing;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ProductListingTest extends BaseTest {
    private ProductListing productPage;

    @BeforeMethod
    public void setupProductPage() {
        driver.get("http://localhost:3000/");
        productPage = new ProductListing(driver);
    }

    @Test(priority = 1, description = "TC_PL_001_002_003_004: Verify all products load on homepage")
    public void testProductsLoadSuccessfully() {
        SoftAssert softCheck = new SoftAssert();
        int count = productPage.getProductCount();
        System.out.println("Total products visible: " + count);
        softCheck.assertTrue(count > 0, "FAIL: No products visible on homepage");
        if (count > 0) {
            softCheck.assertTrue(productPage.verifyAllProductsVisible(),
                "FAIL: One or more product cards missing name/price/image");
        }
        softCheck.assertAll();
    }

    @Test(priority = 2, description = "TC_PL_005: Verify products load correctly for every category")
    public void testProductsLoadByCategory() {
        List<String> categories = productPage.getAllCategoryNames();
        System.out.println("Categories found: " + categories);
        Assert.assertFalse(categories.isEmpty(), "FAIL: No category pills found");

        SoftAssert softCheck = new SoftAssert();
        for (String category : categories) {
            System.out.println("\n--- Testing category: " + category + " ---");
            productPage.selectCategory(category);
            softCheck.assertEquals(productPage.getActiveCategoryName(), category,
                "FAIL: Active pill mismatch for '" + category + "'");
            int count = productPage.getProductCount();
            System.out.println("Products under '" + category + "': " + count);
            if (count > 0) {
                softCheck.assertTrue(productPage.verifyAllProductsVisible(),
                    "FAIL: Invalid product data under '" + category + "'");
            }
        }
        softCheck.assertAll();
    }

    @Test(priority = 3, description = "TC_PL_006: Verify error message when backend is down",
          enabled = false)
    public void testbackendErrorMessage() {
        String expectedError = "Unable to load products. Please check your connection and try again";
        Assert.assertTrue(productPage.isBackendErrorVisible(),
            "FAIL [TC_PL_006]: Backend error message not displayed");
        Assert.assertEquals(productPage.getBackendErrorText(), expectedError,
            "FAIL [TC_PL_006]: Error message text mismatch");
        Assert.assertEquals(productPage.getProductCount(), 0,
            "FAIL [TC_PL_006]: Products still visible despite backend being down");
    }

    @Test(priority = 4, description = "TC_PL_007: Verify Add to Cart button visible and clickable")
    public void testAddToCartButtonVisibleAndClickable() {
        Assert.assertTrue(productPage.getProductCount() > 0,
            "FAIL [TC_PL_007]: No products loaded");
        Assert.assertTrue(productPage.verifyAddToCartButtonVisible(),
            "FAIL [TC_PL_007]: One or more Add to Cart buttons missing or disabled");
    }
}