package tests;

import org.testng.annotations.Test;
import pageObjects.ProductListingPageMen;
import testObjects.BaseTest;

public class MenPage extends BaseTest {

    @Test
    public void redirectMen() throws InterruptedException {


        homePage.goTo();
        ProductListingPageMen productListingPageMen =homePage.menPage();

        productListingPageMen.firstProduct();


}


}