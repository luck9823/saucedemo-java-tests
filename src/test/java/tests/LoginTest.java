package tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@Feature("Login")
@DisplayName("Тесты авторизации")
public class LoginTest extends BaseTest {

    private static final String VALID_PASSWORD = "secret_sauce";

    @Nested
    @DisplayName("Успешный логин")
    @Story("Successful Login")
    class SuccessfulLoginTests {

        @ParameterizedTest(name = "Логин пользователя: {0}")
        @CsvSource({
            "standard_user",
            "performance_glitch_user"
        })
        @DisplayName("Успешный логин валидных пользователей")
        void testSuccessfulLogin(String username) {
            loginPage.open();
            loginPage.login(username, VALID_PASSWORD);

            assertTrue(inventoryPage.isOnInventoryPage(), 
                "Должен быть переход на страницу inventory");
            assertTrue(inventoryPage.isPageLoaded(), 
                "Страница inventory должна загрузиться");
            
            logger.info("Successful login test passed for user: {}", username);
        }
    }

    @Nested
    @DisplayName("Неуспешный логин")
    @Story("Failed Login")
    class FailedLoginTests {

        @Test
        @DisplayName("Логин с неверным паролем")
        void testLoginWithWrongPassword() {
            loginPage.open();
            loginPage.login("standard_user", "wrong_password");

            assertTrue(loginPage.isErrorDisplayed(), 
                "Должна отображаться ошибка");
            assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "Сообщение должно содержать текст о несовпадении");
            
            logger.info("Wrong password test passed");
        }

        @Test
        @DisplayName("Логин заблокированного пользователя")
        void testLoginLockedUser() {
            loginPage.open();
            loginPage.login("locked_out_user", VALID_PASSWORD);

            assertTrue(loginPage.isErrorDisplayed(), 
                "Должна отображаться ошибка");
            assertTrue(loginPage.getErrorMessage().toLowerCase().contains("locked"),
                "Сообщение должно содержать информацию о блокировке");
            
            logger.info("Locked user test passed");
        }

        @ParameterizedTest(name = "Пустое поле: {0}")
        @CsvSource({
            "'', '', Username is required",
            "standard_user, '', Password is required",
            "'', secret_sauce, Username is required"
        })
        @DisplayName("Логин с пустыми полями")
        void testLoginWithEmptyFields(String username, String password, String expectedError) {
            loginPage.open();
            loginPage.login(username, password);

            assertTrue(loginPage.isErrorDisplayed(), 
                "Должна отображаться ошибка");
            assertTrue(loginPage.getErrorMessage().contains(expectedError),
                "Сообщение должно содержать: " + expectedError);
            
            logger.info("Empty fields test passed for: username='{}', password='{}'", username, password);
        }
    }
}
