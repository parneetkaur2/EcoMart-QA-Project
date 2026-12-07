package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Login extends BasePage {

    public Login(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input[placeholder='Email Address']")
    private WebElement emailInput;

    @FindBy(css = "input[placeholder='Password']")
    private WebElement passInput;

    @FindBy(xpath = "//*[@id=\"root\"]/div/main/div/div[2]/form/button")
    private WebElement loginButton;

    @FindBy(xpath = "//div[normalize-space()='Invalid password']")
    private WebElement PassErrorMsg;

    @FindBy(xpath = "//div[normalize-space()='Email not registered']")
    private WebElement EmailErrorMsg;

    @FindBy(xpath = "//div[@class='relative']")
    private WebElement dropMenu;

    @FindBy(xpath = "//button[normalize-space()='Logout']")
    private WebElement logoutButton;

    public void fillLoginForm(String email, String password) {
        writeText(emailInput, email);
        writeText(passInput, password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        click(loginButton);
    }

    public String PassErrorMessage() {
        return readText(PassErrorMsg);
    }

    public String EmailErrorMessage() {
        return readText(EmailErrorMsg);
    }

    public String getValidationTootip() {
        wait.until(ExpectedConditions.visibilityOf(emailInput));
        return emailInput.getAttribute("validationMessage");
    }

    public Login clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(dropMenu));
        click(dropMenu);
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        click(logoutButton);
        return new Login(driver);
    }
}