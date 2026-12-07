package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductCard extends BasePage {

    public ProductCard(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "div.product-info-panel h1")
    private WebElement productName;

    @FindBy(css = "div.product-info-panel .price-tag")
    private WebElement productPrice;

    @FindBy(css = "div.product-info-panel .stock-badge")
    private WebElement stockStatus;

    @FindBy(xpath = "//button[normalize-space()='-']")
    private WebElement decreaseQtyButton;

    @FindBy(xpath = "//button[normalize-space()='+']")
    private WebElement increaseQtyButton;

    @FindBy(xpath = "//button[normalize-space()='-']/following-sibling::*[1]")
    private WebElement quantityDisplay;

    @FindBy(xpath = "//button[normalize-space()='Description']")
    private WebElement descriptionTab;

    @FindBy(xpath = "//button[normalize-space()='Specifications']")
    private WebElement specificationTab;

    @FindBy(xpath = "//button[normalize-space()='Reviews']")
    private WebElement reviewTab;

    @FindBy(css = "div.tab-panel[data-tab='description'], div[class*='description-panel']")
    private WebElement descriptionContent;

    @FindBy(css = "div.tab-panel[data-tab='specifications'], div[class*='spec-panel']")
    private WebElement specificationContent;

    @FindBy(css = "div.tab-panel[data-tab='reviews'], div[class*='review-panel']")
    private WebElement reviewContent;

    @FindBy(xpath = "//button[normalize-space()='+ Add to Cart']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//button[normalize-space()='Buy Now']")
    private WebElement buyNowButton;

    @FindBy(css = "div.product-image-panel button[class*='wishlist'], div.product-image-panel button svg[class*='heart']")
    private WebElement wishlistButton;

    @FindBy(css = "nav [class*='cart'] [class*='count'], nav [class*='cart-badge']")
    private WebElement cartCountBadge;

    @FindBy(css = "nav [class*='wishlist'] [class*='count'], nav [class*='wishlist-badge']")
    private WebElement wishlistCountBadge;

    @FindBy(css = "div[class*='error'], p[class*='error'], [class*='not-found']")
    private WebElement errorMessage;

    public boolean isOnProductCardPage() {
        try {
            wait.until(ExpectedConditions.urlContains("/product/"));
            return driver.getCurrentUrl().contains("/product/");
        } catch (org.openqa.selenium.TimeoutException e) { return false; }
    }

    public String getProductName() {
        wait.until(ExpectedConditions.visibilityOf(productName));
        return productName.getText().trim();
    }

    public String getProductPrice() {
        wait.until(ExpectedConditions.visibilityOf(productPrice));
        return productPrice.getText().trim();
    }

    public boolean isDescriptionContentVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(descriptionContent));
            String text = descriptionContent.getText().trim();
            System.out.println("Description content: " + text);
            return !text.isEmpty();
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("LOG ERROR: Description content not found.");
            return false;
        }
    }

    public String getDescriptionText() {
        try {
            wait.until(ExpectedConditions.visibilityOf(descriptionContent));
            return descriptionContent.getText().trim();
        } catch (org.openqa.selenium.TimeoutException e) { return ""; }
    }

    public void clickDescriptionTab() {
        wait.until(ExpectedConditions.elementToBeClickable(descriptionTab));
        click(descriptionTab);
    }

    public void clickSpecificationTab() {
        wait.until(ExpectedConditions.elementToBeClickable(specificationTab));
        click(specificationTab);
    }

    public void clickReviewTab() {
        wait.until(ExpectedConditions.elementToBeClickable(reviewTab));
        click(reviewTab);
    }

    public boolean isSpecificationContentVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(specificationContent));
            String text = specificationContent.getText().trim();
            System.out.println("Specification content: " + text);
            return !text.isEmpty();
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("LOG ERROR: Specification content not visible.");
            return false;
        }
    }

    public boolean isDescriptionTabContentVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(descriptionContent));
            return descriptionContent.isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) { return false; }
    }

    public boolean isSpecificationTabContentVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(specificationContent));
            return specificationContent.isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) { return false; }
    }

    public boolean isReviewTabContentVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(reviewContent));
            String text = reviewContent.getText().trim();
            System.out.println("Review content: " + text);
            return !text.isEmpty();
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("LOG ERROR: Review content not visible.");
            return false;
        }
    }

    public boolean isUrlUnchanged(String urlBefore) {
        return driver.getCurrentUrl().equals(urlBefore);
    }

    public int getQuantityValue() {
        wait.until(ExpectedConditions.visibilityOf(quantityDisplay));
        String raw = quantityDisplay.getText().trim();
        if (raw.isEmpty()) raw = quantityDisplay.getAttribute("value");
        try { return Integer.parseInt(raw.trim()); }
        catch (NumberFormatException e) {
            System.out.println("LOG ERROR: Could not parse quantity: '" + raw + "'");
            return -1;
        }
    }

    public void clickIncreaseQuantity() {
        wait.until(ExpectedConditions.elementToBeClickable(increaseQtyButton));
        click(increaseQtyButton);
    }

    public void clickDecreaseQuantity() {
        wait.until(ExpectedConditions.elementToBeClickable(decreaseQtyButton));
        click(decreaseQtyButton);
    }

    public String getStockStatusText() {
        try {
            wait.until(ExpectedConditions.visibilityOf(stockStatus));
            return stockStatus.getText().trim();
        } catch (org.openqa.selenium.TimeoutException e) { return ""; }
    }

    public boolean isErrorMessageVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) { return false; }
    }

    public String getErrorMessageText() {
        wait.until(ExpectedConditions.visibilityOf(errorMessage));
        return errorMessage.getText().trim();
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        click(addToCartButton);
    }

    public int getCartCount() {
        try {
            wait.until(ExpectedConditions.visibilityOf(cartCountBadge));
            return Integer.parseInt(cartCountBadge.getText().trim());
        } catch (Exception e) { return 0; }
    }

    public void clickWishlist() {
        wait.until(ExpectedConditions.elementToBeClickable(wishlistButton));
        click(wishlistButton);
    }

    public int getWishlistCount() {
        try {
            wait.until(ExpectedConditions.visibilityOf(wishlistCountBadge));
            return Integer.parseInt(wishlistCountBadge.getText().trim());
        } catch (Exception e) { return 0; }
    }

    public void clickBuyNow() {
        wait.until(ExpectedConditions.elementToBeClickable(buyNowButton));
        click(buyNowButton);
    }
}