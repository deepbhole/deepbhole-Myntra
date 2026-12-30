package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import java.util.Set;

public class SearchResultsPage {
    private WebDriver driver;

    @FindBy(css = "ul.results-base li.product-base")
    private List<WebElement> productList;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public ProductPage selectFirstProduct() {
        String parentWindow = driver.getWindowHandle();
        if (!productList.isEmpty()) {
            productList.get(0).click();
        }

        // Switch to the newly opened product tab
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        return new ProductPage(driver);
    }
}
