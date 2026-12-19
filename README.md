# FruttClock

> Ранняя версия часового виджета: время друга в Красноярске + разница с твоим поясом.

Позже выросла в **[ZimClock](https://github.com/Zimberkik/ZimClock)** — два пояса, foreground-служба и защита от убийства виджета лаунчером. Этот репозиторий — архив первой версии.

## Что делает

- Виджет с временем в Красноярске.
- Показывает разницу с твоим часовым поясом.
- Обновляется по системному времени.

## Скачать

**[FruttClock 1.0 →](https://github.com/Zimberkik/FruttClock/releases/latest)**

Файл: `FruttClock-1.0.apk` (debug-подпись).

> Для повседневного использования лучше **ZimClock**: там два пояса и служба, которая не даёт виджету обнуляться.

## Установка

1. Разрешить установку из неизвестных источников.
2. Открыть APK и установить.
3. Добавить виджет на главный экран.

## Сборка

```powershell
$env:ANDROID_HOME = 'C:\Users\NAVI\AppData\Local\Android\Sdk'
.\gradlew.bat assembleDebug
```

APK: `app\build\outputs\apk\debug\app-debug.apk`.

> AGP не любит кириллицу в пути проекта — если сборка ругается, скопируй проект в ASCII-папку или добавь `android.overridePathCheck=true` в `gradle.properties`.

## Требования

- Android 8.0+ (minSdk 26)
- Gradle 9.6.0 (wrapper), AGP 9.5.2, JDK 25, SDK platform 37

## Структура

| Путь | Что это |
|---|---|
| `app\src\main\java\com\zimberkik\fruttclock\MainActivity.java` | весь код: интерфейс + виджет |
| `app\src\main\res\...` | разметка, иконки, темы |
| `gradle\libs.versions.toml` | версии AGP и библиотек |
| `bin\FruttClock-1.0.apk` | готовый APK |

## Лицензия

MIT — делай что хочешь, только сохрани копирайт. См. [LICENSE](LICENSE).

---

Часть коллекции **ZimSoft** → [все проекты](https://github.com/Zimberkik)
