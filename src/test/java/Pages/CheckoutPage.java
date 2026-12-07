package Pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // CONFIRM ALL OF THESE IN DEVTOOLS: they are guesses based on the Registration page
    @FindBy(xpath = "//input[contains(@placeholder,'Name')]")
    private WebElement nameInput;

    @FindBy(xpath = "//input[contains(@placeholder,'Phone')]")
    private WebElement phoneInput;

    @FindBy(xpath = "//input[contains(@placeholder,'Pincode') or contains(@placeholder,'PIN')]")
    private WebElement pincodeInput;

    @FindBy(xpath = "//input[contains(@placeholder,'City')]")
    private WebElement cityInput;

    @FindBy(xpath = "//input[contains(@placeholder,'State')]")
    private WebElement stateInput;

    @FindBy(xpath = "//textarea[contains(@placeholder,'Address')] | //input[contains(@placeholder,'Address')]")
    private WebElement addressInput;

    @FindBy(xpath = "//button[contains(.,'Continue') or contains(.,'Place Order') or contains(.,'Save') or contains(.,'Proceed')]")
    private WebElement submitButton;

    private final By errorMessages =
            By.xpath("//*[contains(@class,'text-red') or contains(@class,'error')]");

    public void fillAddress(String name, String phone, String pincode,
                            String city, String state, String address) {
        writeText(nameInput, name);
        writeText(phoneInput, phone);
        writeText(pincodeInput, pincode);
        writeText(cityInput, city);
        writeText(stateInput, state);
        writeText(addressInput, address);
    }

    public void submit() {
        click(submitButton);
    }

    // True if the page shows a red/error message OR the browser flags a field as invalid
    public boolean isValidationErrorShown() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(d -> visibleErrorExists() || browserFlagsInvalidField());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private boolean visibleErrorExists() {
        List<WebElement> errors = driver.findElements(errorMessages);
        return errors.stream().anyMatch(e -> e.isDisplayed() && !e.getText().trim().isEmpty());
    }

    private boolean browserFlagsInvalidField() {
        Object result = ((JavascriptExecutor) driver).executeScript(
                "return document.querySelectorAll('input:invalid, textarea:invalid').length;");
        return result instanceof Long && (Long) result > 0;
    }
}