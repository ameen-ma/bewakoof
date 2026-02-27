package pageObjects;

import abstracts.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductListingPageMen extends AbstractComponents {
    WebDriver driver;

    public ProductListingPageMen(WebDriver driver){
    super(driver);
    this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//section[@class=\"sc-b87e227e-2 kNBhhb !pt-2\"]//section[@data-productindex=\"product-card-index-0\"]")
    WebElement product;
    @FindBy(xpath = "//label[@data-testid=\"size-XL\"]")
    WebElement XLSize;
    @FindBy(xpath = "//button[@aria-label=\"add to bag \"]")
    WebElement addBag;

    public void firstProduct() throws InterruptedException {
        Thread.sleep(3000);
        product.click();
        Thread.sleep(3000);
        XLSize.click();
        Thread.sleep(3000);
        addBag.click();

    }

}
