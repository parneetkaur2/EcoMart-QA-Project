package Scripts;

import Pages.CheckoutPage;
import Pages.Login;
import Pages.ProductCard;
import Utils.ExcelReader;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void openCheckoutPage() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Log in
        driver.get("http://localhost:3000/login");
        Login login = new Login(driver);
        login.fillLoginForm("parneetkaurchani@gmail.com", "Parneet@123");
        login.clickLogin();
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/"));

        // Buy Now on product 1 leads to the checkout page
        driver.get("http://localhost:3000/product/1");
        new ProductCard(driver).clickBuyNow();
        wait.until(ExpectedConditions.urlContains("/checkout"));

        checkoutPage = new CheckoutPage(driver);
    }

    @DataProvider(name = "checkoutData")
    public Object[][] checkoutData() {
        return ExcelReader.readCheckoutData("test-data/Checkout_TestData.xlsx", "Checkout Test Data");
    }

    @Test(dataProvider = "checkoutData")
    public void testCheckoutForm(String name, String phone, String pincode, String city,
                                 String state, String address, String expected, String scenario) {
        System.out.println("Scenario: " + scenario);

        checkoutPage.fillAddress(name, phone, pincode, city, state, address);
        checkoutPage.submit();

        boolean errorShown = checkoutPage.isValidationErrorShown();

        if (expected.equalsIgnoreCase("Valid")) {
            Assert.assertFalse(errorShown, "[" + scenario + "] valid data was rejected");
        } else {
            Assert.assertTrue(errorShown, "[" + scenario + "] invalid data was accepted, no validation shown");
        }
    }
}