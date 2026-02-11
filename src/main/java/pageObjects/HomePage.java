    package pageObjects;

    import abstracts.AbstractComponents;
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.WebElement;
    import org.openqa.selenium.support.FindBy;
    import org.openqa.selenium.support.PageFactory;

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

        public void menPage(){
            men.click();
        }
    }
