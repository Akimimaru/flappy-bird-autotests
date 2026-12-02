# Flappy Bird — автотесты (портфолио)

Android-игра на Kotlin с набором E2E UI-автотестов на **Kaspresso + UiAutomator**.

[![Android UI Tests](https://github.com/Akimimaru/flappy-bird-autotests/actions/workflows/android-tests.yml/badge.svg)](https://github.com/Akimimaru/flappy-bird-autotests/actions/workflows/android-tests.yml)
## Стек

- **Kotlin**, Android SDK
- **JUnit 4**, **AndroidJUnit4**
- **Kaspresso** — фреймворк для UI-тестов (обёртка над Espresso + UiAutomator)
- **UiAutomator** — для работы с канвасом (игровое поле) и системными кнопками
- **Page Object** — паттерн, все локаторы вынесены в отдельные классы
- **GitHub Actions** — CI для автоматического прогона тестов на эмуляторе

## Структура тестов
```text
app/src/androidTest/java/com/example/flappybird/
├── MainScreen.kt          # Page Object: главное меню
├── SkinsScreen.kt         # Page Object: экран выбора скинов
├── SettingsScreen.kt      # Page Object: экран настроек
├── GameScreen.kt          # Page Object: игровой экран (канвас)
├── MainFlowTest.kt        # Сценарий: меню → скины → выбор → назад → игра
├── SkinsFlowTest.kt       # Сценарий: открытие главного меню и скинов
├── SettingsTest.kt        # Сценарий: настройки → сложность → назад
└── GameTest.kt            # Сценарий: игра → тапы → назад в меню
