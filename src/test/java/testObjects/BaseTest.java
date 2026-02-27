package testObjects;

import abstracts.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import pageObjects.HomePage;
import pageObjects.ProductListingPageMen;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {

public WebDriver driver;

public AbstractComponents abstractComponents;
public HomePage homePage;
public ProductListingPageMen productListingPageMen;

@BeforeMethod
public void initializeDriver() throws IOException {
    Properties properties = new Properties();
    FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/main/java/resources/GlobalDataProperties.properties");

    properties.load(fis);

    String browserName = properties.getProperty("browser");

    if (browserName.equalsIgnoreCase("chrome")) {

        driver = new ChromeDriver();
    } else {
        driver = new FirefoxDriver();
    }
    homePage=new HomePage(driver);

}

}
