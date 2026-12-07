package Scripts;

import Pages.Login;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    private Login loginPage;

    @BeforeMethod
    public void intializeLoginSetup() {
        driver.get("http://localhost:3000/login");
        loginPage = new Login(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @Test(priority = 1, description = "TC_Login_008: Valid user Login", enabled = false)
    public void testValidUser() {
        loginPage.fillLoginForm("parneetkaurchani@gmail.com", "Parneet@123");
        loginPage.clickLogin();
        Assert.assertTrue(driver.getCurrentUrl().contains("localhost:3000/"));
    }

    @Test(priority = 2, description = "TC_Login_009: Invalid Login - Wrong Password", enabled = false)
    public void testWrongPassword() {
        loginPage.fillLoginForm("parneetkaurchani@gmail.com", "Parneet@1234");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.PassErrorMessage(), "Invalid password");
    }

    @Test(priority = 3, description = "TC_Login_010: Invalid Login - Unregistered Email", enabled = false)
    public void testUnregisteredMail() {
        loginPage.fillLoginForm("parneet12345432@gmail.com", "Parneet@123");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.EmailErrorMessage(), "Email not registered");
    }

    @Test(priority = 4, description = "TC_Login_011: Invalid Login - Invalid Email Format", enabled = false)
    public void testInvalidEmail() {
        loginPage.fillLoginForm("parneetkaurchanigmail.com", "Parneet@123");
        loginPage.clickLogin();
        String expectedMsg = loginPage.getValidationTootip();
        Assert.assertEquals(expectedMsg,
            "Please include an '@' in the email address. 'parneetkaurchanigmail.com' is missing an '@'.");
    }

    @Test(priority = 5, description = "TC_Login_012: Login with empty fields", enabled = false)
    public void testEmptyFields() {
        loginPage.fillLoginForm("", "");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getValidationTootip(), "Please fill out this field.");
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test(priority = 6, description = "TC_Login_013: Logout Functionality")
    public void testLogout() {
        loginPage.fillLoginForm("parneetkaurchani@gmail.com", "Parneet@123");
        loginPage.clickLogin();
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/"));
        loginPage.clickLogout();
    }
}