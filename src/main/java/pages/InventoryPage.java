package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    private static final By INVENTORY_LIST = By.className("inventory_list");
    private static final By PAGE_TITLE = By.className("title");
    private static final By SHOPPING_CART = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить загрузку страницы inventory")
    public boolean isPageLoaded() {
        return isElementVisible(INVENTORY_LIST);
    }

    @Step("Получить заголовок страницы")
    public String getPageTitle() {
        return getText(PAGE_TITLE);
    }

    @Step("Проверить видимость корзины")
    public boolean isCartVisible() {
        return isElementVisible(SHOPPING_CART);
    }

    @Step("Проверить что находимся на странице inventory")
    public boolean isOnInventoryPage() {
        return getCurrentUrl().contains("inventory.html");
    }
}
