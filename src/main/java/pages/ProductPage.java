package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage {
    private WebDriverWait wait;

    @FindBy(css = "div.size-buttons-buttonContainer button:not(.size-buttons-size-button-disabled)")
    private List<WebElement> availableSizes;

    @FindBy(xpath = "//div[contains(@class,'pdp-add-to-bag')]")
    private WebElement addToBagButton;

    @FindBy(css = "span.desktop-badge")
    private WebElement bagCountBadge;

    public ProductPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void selectFirstAvailableSize() {
        wait.until(ExpectedConditions.visibilityOfAllElements(availableSizes));
        if (!availableSizes.isEmpty()) {
            availableSizes.get(0).click();
        }
    }

    public void clickAddToBag() {
        wait.until(ExpectedConditions.elementToBeClickable(addToBagButton)).click();
    }

    public String getBagItemCount() {
        wait.until(ExpectedConditions.visibilityOf(bagCountBadge));
        return bagCountBadge.getText();
    }
}
