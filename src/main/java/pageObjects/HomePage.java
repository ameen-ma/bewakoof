    package pageObjects;

    import abstracts.AbstractComponents;
    import org.openqa.selenium.By;
    import org.openqa.selenium.TimeoutException;
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.WebElement;
    import org.openqa.selenium.support.FindBy;
    import org.openqa.selenium.support.PageFactory;
    import org.openqa.selenium.support.ui.ExpectedConditions;
    import org.openqa.selenium.support.ui.WebDriverWait;

    import java.time.Duration;

    public class HomePage extends AbstractComponents {

        WebDriver driver;
        public HomePage (WebDriver driver){

        super (driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);

        }

        public void goTo(){
        driver.get("https://www.bewakoof.com/");
        }
        @FindBy (xpath = "//a[@href=\"/men-clothing\"]")
        WebElement men;
        @FindBy(xpath="//button[@id=\"wzrk-cancel\"]")
        WebElement cancel;

        public ProductListingPageMen menPage() throws InterruptedException {

            men.click();
            Thread.sleep(3000);
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                WebElement cancel = wait.until(
                        ExpectedConditions.elementToBeClickable(By.id("wzrk-cancel"))
                );
                cancel.click();
                System.out.println("Cancel popup clicked");
            } catch (TimeoutException e) {
                System.out.println("Cancel button did not appear");
            }

            return new ProductListingPageMen(driver);
        }
    }
