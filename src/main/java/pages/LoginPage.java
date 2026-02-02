package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final String URL = "https://www.saucedemo.com/";

    private static final By USERNAME_INPUT = By.id("user-name");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу логина")
    public LoginPage open() {
        driver.get(URL);
        logger.info("Opened login page: {}", URL);
        return this;
    }

    @Step("Ввести имя пользователя: {username}")
    public LoginPage enterUsername(String username) {
        enterText(USERNAME_INPUT, username);
        return this;
    }

    @Step("Ввести пароль")
    public LoginPage enterPassword(String password) {
        enterText(PASSWORD_INPUT, password);
        return this;
    }

    @Step("Нажать кнопку Login")
    public LoginPage clickLogin() {
        click(LOGIN_BUTTON);
        return this;
    }

    @Step("Выполнить логин: {username}")
    public LoginPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;
    }

    @Step("Получить текст ошибки")
    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    @Step("Проверить отображение ошибки")
    public boolean isErrorDisplayed() {
        return isElementVisible(ERROR_MESSAGE);
    }
}
