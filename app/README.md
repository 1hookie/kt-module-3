# Практические работы модуля 3

Проект Kotlin и Jetpack Compose. Задания 1–7 открываются из меню приложения. Для задания 8 подготовлены два unit-теста и три UI-теста.

## Первый запуск

1. Распакуйте архив и откройте терминал в папке `KotlinModule3`.
2. Откройте папку проекта в Android Studio. Для Gradle выберите JDK 17, в SDK Manager установите Android SDK Platform 35. Выполните Gradle Sync.
3. Запустите конфигурацию `app` на эмуляторе или на устройстве с Android API 26 и выше.

Первый запуск требует сети для скачивания Gradle и зависимостей. Gradle Wrapper, шрифт Manrope и его лицензия SIL OFL входят в комплект. Скрипт `setup.py` можно использовать для восстановления этих файлов. Схемы Material 3 основаны на экспорте Material Theme Builder для цвета `#825500` из [руководства Android Developers](https://developer.android.com/codelabs/jetpack-compose-theming). Шрифт взят из [Google Fonts](https://fonts.google.com/specimen/Manrope).

## Где искать код

Основной пакет расположен в `app/src/main/java/com/example/todolist`.

| № | Основные файлы | Что открыть или проверить |
|---|---|---|
| 1 | `presentation/ui/screen/CardListScreen.kt`, `res/drawable` | Прокрутить карточки до конца списка. |
| 2 | `presentation/theme/Color.kt`, `Theme.kt`, `Type.kt`, `Shape.kt`, `ThemeScreen.kt` | Переключить палитру и сравнить три формы карточек. |
| 3 | `MainActivity.kt` | Фильтр Logcat `tag:Module3Lifecycle`. Свернуть, открыть и повернуть приложение. |
| 4 | `CounterViewModel.kt`, `CounterScreen.kt` | Увеличить значение несколько раз и повернуть экран. |
| 5 | `navigation/ModuleNavHost.kt` | Открыть Home, затем Details и вернуться. |
| 6 | `AdaptiveScreen.kt`, `MainActivity.kt` | В узком окне одна колонка, в широком две. |
| 7 | `data`, `domain`, `presentation`, `navigation`, `assets/todos.json` | Открыть детальный экран, вернуться и переключить чекбокс. |
| 8 | `app/src/test/.../TodoUseCasesTest.kt`, `app/src/androidTest/.../TodoUiTest.kt` | Запустить unit- и UI-тесты. |

Статусы TodoList хранятся в памяти репозитория. Они переживают поворот Activity вместе с ViewModel и возвращаются к данным JSON после полного завершения приложения.

## Проверки из терминала

macOS/Linux:

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest
./gradlew :app:connectedDebugAndroidTest
```

Windows PowerShell:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
.\gradlew.bat :app:connectedDebugAndroidTest
```

Для UI-тестов требуется запущенный эмулятор или подключённое устройство. После публикации репозитория на GitHub вставьте его адрес в раздел «Задание 8» отчёта.
