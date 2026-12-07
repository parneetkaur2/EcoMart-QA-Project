package Scripts;

import Pages.ProductCard;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductCardTest extends BaseTest {
    private ProductCard productCardPage;

    // Samsung Galaxy S24 — ID 1, confirmed from API response
    private static final String PRODUCT_URL   = "http://localhost:3000/product/1";
    private static final String PRODUCT_NAME  = "Samsung Galaxy S24";
    private static final String PRODUCT_PRICE = "Rs 59,999";

    @BeforeMethod
    public void initProductCardPage() {
        driver.get(PRODUCT_URL);
        productCardPage = new ProductCard(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test(priority = 1, description = "TC_PD_008: Verify product detail page opens")
    public void testProductDetailPageOpens() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/product/1"),
            "FAIL [TC_PD_008]: Not on product detail page. URL: " + driver.getCurrentUrl());
    }

    @Test(priority = 2, description = "TC_PD_009: Verify correct product name is shown")
    public void testProductNameVisible() {
        String actualName = productCardPage.getProductName();
        System.out.println("Expected : " + PRODUCT_NAME);
        System.out.println("Actual   : " + actualName);
        Assert.assertEquals(actualName, PRODUCT_NAME, "FAIL [TC_PD_009]: Product name mismatch.");
    }

    @Test(priority = 3, description = "TC_PD_010: Verify correct product price is shown")
    public void testProductPriceVisible() {
        String actualPrice = productCardPage.getProductPrice();
        System.out.println("Expected : " + PRODUCT_PRICE);
        System.out.println("Actual   : " + actualPrice);
        Assert.assertEquals(
            actualPrice.replaceAll("\\s+", " "),
            PRODUCT_PRICE.replaceAll("\\s+", " "),
            "FAIL [TC_PD_010]: Product price mismatch.");
    }

    @Test(priority = 4, description = "TC_PD_011: Verify product description is visible")
    public void testProductDescriptionVisible() {
        boolean visible = productCardPage.isDescriptionContentVisible();
        System.out.println("Description shown: " + productCardPage.getDescriptionText());
        Assert.assertTrue(visible, "FAIL [TC_PD_011]: Description not visible.");
    }

    @Test(priority = 5, description = "TC_PD_012: Verify specifications tab works")
    public void testProductSpecificationsVisible() {
        productCardPage.clickSpecificationTab();
        Assert.assertTrue(productCardPage.isSpecificationContentVisible(),
            "FAIL [TC_PD_012]: Specifications not visible — specifications=null in DB, flag to dev.");
    }
}