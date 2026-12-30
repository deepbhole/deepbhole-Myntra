package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchResultsPage;

public class MyntraEndToEndTest extends BaseTest {

    @Test(description = "Verify searching a product, selecting size, and adding to bag")
    public void testSearchAndAddToBag() {
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.searchProduct("Women Casual Shirts Blue");

        ProductPage productPage = resultsPage.selectFirstProduct();
        productPage.selectFirstAvailableSize();
        productPage.clickAddToBag();

        String bagCount = productPage.getBagItemCount();
        Assert.assertEquals(bagCount, "1", "Bag count did not update to 1!");
    }
}

