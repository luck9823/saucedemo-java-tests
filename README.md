# SauceDemo Login Tests (Java)

Автоматизированные тесты для страницы логина [SauceDemo](https://www.saucedemo.com/).

## Технологии

- Java 17
- Selenium WebDriver
- JUnit 5
- Allure Reports
- Maven
- Page Object Model

## Структура проекта
```
src/
├── main/java/
│   ├── pages/
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   └── InventoryPage.java
│   └── utils/
│       └── WebDriverFactory.java
└── test/java/
    └── tests/
        ├── BaseTest.java
        └── LoginTest.java
```

## Тестовые сценарии

| # | Тест | Описание |
|---|------|----------|
| 1 | Успешный логин | standard_user, performance_glitch_user |
| 2 | Неверный пароль | Проверка сообщения об ошибке |
| 3 | Заблокированный пользователь | locked_out_user |
| 4 | Пустые поля | Валидация обязательных полей |

## Запуск тестов

### Все тесты
```bash
mvn clean test
```

### С Allure отчётом
```bash
mvn clean test
mvn allure:serve
```

## Паттерны проектирования

- **Page Object Model** - инкапсуляция работы со страницами
- **Factory** - создание WebDriver для разных браузеров

## Автор

Fayzulla

## Версия

- v1.0.0 - Initial release
