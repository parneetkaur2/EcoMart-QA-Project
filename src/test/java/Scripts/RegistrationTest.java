package Scripts;

import Pages.Registration;
import java.time.Duration;
import java.util.UUID;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {
    private Registration registrationPage;
    private String uniqueMail  = getRandomEmail();
    private String uniquePhone = getRandomPhone();

    private String getRandomEmail() {
        return "parneet" + UUID.randomUUID() + "@gmail.com";
    }

    private String getRandomPhone() {
        long min = 7000000000L;
        long max = 9999999999L;
        long randomNum = min + (long)(Math.random() * (max - min + 1));
        return String.valueOf(randomNum);
    }

    @BeforeMethod
    public void initializetestSetup() {
        driver.get("http://localhost:3000/register");
        registrationPage = new Registration(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        uniqueMail  = getRandomEmail();
        uniquePhone = getRandomPhone();
    }

    private void EmailErrorMessage(String expectedMessage) {
        String actualMessage = registrationPage.MailErrorMsg();
        Assert.assertEquals(actualMessage, expectedMessage);
    }

    @Test(priority = 1, description = "TC_Reg_001: Register with valid details")
    public void testValidRegistration() {
        registrationPage.fillRegistrationForm(
            "Parneet Kaur", uniqueMail, uniquePhone, "Female", "Parneet@123", "Parneet@123");
        registrationPage.clickSubmit();
        wait.until(ExpectedConditions.urlContains("/login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test(priority = 2, description = "TC_Reg_002: Register with already existing Email")
    public void testExistingEmail() {
        registrationPage.fillRegistrationForm(
            "Parneet Kaur", "parneetkaurchani@gmail.com", uniquePhone,
            "Female", "Parneet@123", "Parneet@123");
        registrationPage.clickSubmit();
        EmailErrorMessage("Email already registered!");
    }

    @Test(priority = 3, description = "TC_Reg_003: Register with empty required fields")
    public void testRegistrationWithEmptyFields() {
        registrationPage.fillRegistrationForm("", "", "", "Female", "", "");
        registrationPage.closeErrorPopupIfVisible();
        registrationPage.clickSubmit();
        Assert.assertTrue(driver.getCurrentUrl().contains("/register"));
    }

    @Test(priority = 4, description = "TC_Reg_004_A: Register with invalid email format", enabled = false)
    public void testRegistrationWithInvalidEmail() {
        registrationPage.fillRegistrationForm(
            "Parneet Kaur", "parneetkaurchani@gmailcom", uniquePhone,
            "Female", "Parneet@123", "Parneet@123");
        registrationPage.clickSubmit();
    }

    @Test(priority = 5, description = "TC_Reg_004_B: Register with invalid email format")
    public void testRegistrationWith_InvalidEmail() {
        registrationPage.fillRegistrationForm(
            "Parneet Kaur", "parneetkaurchanigmail.com", uniquePhone,
            "Female", "Parneet@123", "Parneet@123");
        registrationPage.closeErrorPopupIfVisible();
        registrationPage.clickSubmit();
        Assert.assertTrue(driver.getCurrentUrl().contains("/register"));
    }

    @Test(priority = 6, description = "TC_Reg_004_C: Register with invalid email format", enabled = false)
    public void testRegistrationWithInvalid_Email() {
        registrationPage.fillRegistrationForm(
            "Parneet Kaur", "parneetkaurchani@gmail.om", uniquePhone,
            "Female", "Parneet@123", "Parneet@123");
        registrationPage.clickSubmit();
    }

    @Test(priority = 7, description = "TC_Reg_005: Register with mismatched passwords")
    public void testMismatchedPassword() {
        registrationPage.fillRegistrationForm(
            "Parneet kaur", uniqueMail, uniquePhone,
            "Female", "Parneet@1234", "Parneet@123");
        registrationPage.clickSubmit();
        registrationPage.closeErrorPopupIfVisible();
        String expectedError = registrationPage.PhoneErrorExpected();
        String actualError   = registrationPage.PhoneErrorActual();
        Assert.assertEquals(expectedError, actualError);
    }

    @Test(priority = 8, description = "TC_Reg_006: Register with wrong phone number format")
    public void testWrongPhoneFormat() {
        registrationPage.fillRegistrationForm(
            "Parneet Kaur", uniqueMail, "88732637",
            "Female", "Parneet@123", "Parneet@123");
        registrationPage.closeErrorPopupIfVisible();
        registrationPage.clickSubmit();
        registrationPage.closeErrorPopupIfVisible();
        registrationPage.clickSubmit();
        String expected = registrationPage.PhoneErrorExpected();
        String actual   = registrationPage.PhoneErrorActual();
        Assert.assertEquals(expected, actual);
    }

    @Test(priority = 9, description = "TC_Reg_007: Register with same phone number")
    public void testSamePhoneNumber() {
        registrationPage.fillRegistrationForm(
            "Parneet Kaur", uniqueMail, "8837863406",
            "Female", "Parneet@123", "Parneet@123");
        registrationPage.clickSubmit();
        registrationPage.closeErrorPopupIfVisible();
        String expected = registrationPage.PhoneErrorExpected();
        String actual   = registrationPage.PhoneErrorActual();
        Assert.assertEquals(expected, actual);
    }
}