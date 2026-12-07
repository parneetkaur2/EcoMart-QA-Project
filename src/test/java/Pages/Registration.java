package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class Registration extends BasePage {

    public Registration(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@placeholder='Full Name']")
    private WebElement nameInput;

    @FindBy(xpath = "//input[@placeholder='Email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@placeholder='Phone Number (10 digits)']")
    private WebElement phoneInput;

    @FindBy(tagName = "select")
    private WebElement gender;

    @FindBy(xpath = "//input[@placeholder='Password (min 8 characters)']")
    private WebElement passwordInput;

    @FindBy(xpath = "//input[@placeholder='Confirm Password']")
    private WebElement confirmInput;

    @FindBy(xpath = "//button[normalize-space()='Register']")
    private WebElement createAcc;

    @FindBy(xpath = "(//div[@class='mb-4 rounded-2xl border border-red-200 bg-red-50 px-4 py-3 text-sm font-semibold text-red-700'])[1]")
    private WebElement mailError;

    @FindBy(xpath = "(//p[@class='mt-1.5 px-1 text-xs font-semibold leading-snug text-red-400'])[1]")
    private WebElement phoneError;

    @FindBy(xpath = "(//div[@class='w-full max-w-sm rounded-2xl border border-red-500/30 bg-[#1a1a1a] p-6 shadow-2xl'])[1]")
    private WebElement PopupMsg;

    @FindBy(xpath = "//button[contains(text(),'Got it — Fix Now')]")
    private WebElement errorPopup;

    public void fillRegistrationForm(String name, String email, String phone,
            String genderOptions, String password, String confirmPass) {
        writeText(nameInput, name);
        writeText(emailInput, email);
        writeText(phoneInput, phone);
        Select selectGender = new Select(gender);
        selectGender.selectByVisibleText(genderOptions);
        writeText(passwordInput, password);
        writeText(confirmInput, confirmPass);
    }

    public void clickSubmit() {
        click(createAcc);
    }

    public String MailErrorMsg() {
        wait.until(ExpectedConditions.visibilityOf(mailError));
        return mailError.getText();
    }

    public String PhoneErrorExpected() {
        wait.until(ExpectedConditions.visibilityOf(phoneError));
        return phoneError.getText();
    }

    public String PhoneErrorActual() {
        wait.until(ExpectedConditions.visibilityOf(phoneError));
        return phoneError.getText();
    }

    public String ValidationPopupMsg() {
        wait.until(ExpectedConditions.visibilityOf(PopupMsg));
        return PopupMsg.getText();
    }

    public void closeErrorPopupIfVisible() {
        try {
            if (errorPopup.isDisplayed()) {
                click(errorPopup);
            }
        } catch (Exception e) {}
    }
}