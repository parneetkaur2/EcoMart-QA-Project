package Pages;

import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductListing extends BasePage {

    public ProductListing(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".category-row .category-pill")
    private List<WebElement> allCategoryPills;

    @FindBy(css = ".category-row .category-pill.active")
    private WebElement activeCategoryPill;

    @FindBy(xpath = "//button[@type='button'][normalize-space()='+ Add to Cart']")
    private List<WebElement> addToCartButtons;

    // --- Product count ---
    public int getProductCount() {
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector(".product-grid > div")));
            return driver.findElements(By.cssSelector(".product-grid > div")).size();
        } catch (org.openqa.selenium.TimeoutException e) {
            return 0;
        }
    }

    // --- Verify all products have name, price, image ---
    public boolean verifyAllProductsVisible() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.cssSelector(".product-grid > div")));

        List<WebElement> freshProducts = driver.findElements(By.cssSelector(".product-grid > div"));
        List<WebElement> freshNames    = driver.findElements(By.cssSelector(".product-grid > div h3"));
        List<WebElement> freshPrices   = driver.findElements(By.cssSelector(".product-grid .price-tag"));
        List<WebElement> freshImages   = driver.findElements(By.cssSelector(".product-grid article > div:first-child"));

        if (freshProducts.isEmpty()) return false;

        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (int i = 0; i < freshProducts.size(); i++) {
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", freshProducts.get(i));

            String name  = waitForNonEmptyText(freshNames.get(i));
            String price = waitForNonEmptyText(freshPrices.get(i));
            boolean img  = freshImages.get(i).isDisplayed();

            System.out.println("LOG AUDIT [" + i + "]: " + name + " | " + price + " | ImgVisible=" + img);

            if (name.isEmpty() || price.isEmpty() || !img) {
                System.out.println("LOG ERROR: Validation failed at index " + i);
                return false;
            }
        }
        return true;
    }

    private String waitForNonEmptyText(WebElement element) {
        try {
            wait.until(d -> !element.getText().trim().isEmpty());
        } catch (org.openqa.selenium.TimeoutException ignored) {}
        return element.getText().trim();
    }

    // --- Category methods ---
    public List<String> getAllCategoryNames() {
        wait.until(ExpectedConditions.visibilityOfAllElements(allCategoryPills));
        return allCategoryPills.stream()
            .map(pill -> pill.getText().trim())
            .filter(text -> !text.isEmpty())
            .collect(Collectors.toList());
    }

    public void selectCategory(String categoryName) {
        WebElement tab = driver.findElement(By.xpath(
            "//div[@class='category-row']//button[normalize-space()='" + categoryName + "']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", tab);
        js.executeScript("arguments[0].click();", tab);
        wait.until(ExpectedConditions.textToBePresentInElement(activeCategoryPill, categoryName));
    }

    public String getActiveCategoryName() {
        wait.until(ExpectedConditions.visibilityOf(activeCategoryPill));
        return activeCategoryPill.getText().trim();
    }

    // --- Add to Cart buttons ---
    public boolean verifyAddToCartButtonVisible() {
        if (addToCartButtons.isEmpty()) {
            System.out.println("LOG ERROR: No Add to Cart buttons found.");
            return false;
        }
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (int i = 0; i < addToCartButtons.size(); i++) {
            WebElement button = addToCartButtons.get(i);
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", button);
            try {
                wait.until(ExpectedConditions.elementToBeClickable(button));
            } catch (org.openqa.selenium.TimeoutException e) {
                System.out.println("LOG ERROR: Add to Cart at index " + i + " not clickable.");
                return false;
            }
            System.out.println("LOG AUDIT [" + i + "]: AddToCart | Visible=" +
                button.isDisplayed() + " | Enabled=" + button.isEnabled());
            if (!button.isDisplayed() || !button.isEnabled()) return false;
        }
        return true;
    }

    // --- Backend error ---
    public boolean isBackendErrorVisible() {
        String[] selectors = {
            "//span[contains(text(),'Unable to load')]",
            "//p[contains(text(),'Unable to load')]",
            "//div[contains(text(),'Unable to load')]",
            "//*[contains(text(),'Unable to load products')]",
            "//*[contains(text(),'check your connection')]",
            "//*[contains(text(),'Something went wrong')]",
            "//*[contains(text(),'Failed to fetch')]",
            "//*[contains(text(),'Network Error')]"
        };
        for (String selector : selectors) {
            try {
                WebElement el = driver.findElement(By.xpath(selector));
                if (el.isDisplayed()) {
                    System.out.println("LOG: Error element found: " + selector);
                    System.out.println("LOG: Error text: " + el.getText());
                    return true;
                }
            } catch (Exception ignored) {}
        }
        System.out.println("LOG INFO: Page text:\n" +
            driver.findElement(By.tagName("body")).getText());
        return false;
    }

    public String getBackendErrorText() {
        String[] selectors = {
            "//span[contains(text(),'Unable to load')]",
            "//p[contains(text(),'Unable to load')]",
            "//div[contains(text(),'Unable to load')]",
            "//*[contains(text(),'Unable to load products')]",
            "//*[contains(text(),'check your connection')]",
            "//*[contains(text(),'Something went wrong')]",
            "//*[contains(text(),'Network Error')]"
        };
        for (String selector : selectors) {
            try {
                WebElement el = driver.findElement(By.xpath(selector));
                if (el.isDisplayed()) return el.getText().trim();
            } catch (Exception ignored) {}
        }
        return "";
    }

    // --- Click product card ---
    public void clickProductCard(int index) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.cssSelector(".product-grid > div")));
        List<WebElement> freshProducts = driver.findElements(By.cssSelector(".product-grid > div"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", freshProducts.get(index));
        js.executeScript("arguments[0].click();", freshProducts.get(index));
    }

    public String clickProductCardAndGetName(int index) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.cssSelector(".product-grid > div")));
        List<WebElement> freshProducts = driver.findElements(By.cssSelector(".product-grid > div"));
        List<WebElement> freshNames    = driver.findElements(By.cssSelector(".product-grid > div h3"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", freshProducts.get(index));
        wait.until(d -> !freshNames.get(index).getText().trim().isEmpty());
        String name = freshNames.get(index).getText().trim();
        System.out.println("Name captured from listing: " + name);
        js.executeScript("arguments[0].click();", freshProducts.get(index));
        return name;
    }

    public String clickProductCardAndGetPrice(int index) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.cssSelector(".product-grid > div")));
        List<WebElement> freshProducts = driver.findElements(By.cssSelector(".product-grid > div"));
        List<WebElement> freshPrices   = driver.findElements(By.cssSelector(".product-grid .price-tag"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", freshProducts.get(index));
        wait.until(d -> !freshPrices.get(index).getText().trim().isEmpty());
        String price = freshPrices.get(index).getText().trim();
        System.out.println("Price captured from listing: " + price);
        js.executeScript("arguments[0].click();", freshProducts.get(index));
        return price;
    }
}