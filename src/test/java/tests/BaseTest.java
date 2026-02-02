package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.LoginPage;
import pages.InventoryPage;
import utils.WebDriverFactory;

public class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected InventoryPage inventoryPage;
    protected Logger logger = LoggerFactory.getLogger(this.getClass());

    @BeforeEach
    void setUp() {
        driver = WebDriverFactory.createDriver(WebDriverFactory.Browser.CHROME, false);
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        logger.info("Test started - browser opened");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
            logger.info("Test finished - browser closed");
        }
    }
}
