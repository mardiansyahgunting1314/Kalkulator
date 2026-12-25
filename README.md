# Kalkulator

A simple calculator app for Android, similar to the one found on most devices, built from scratch in Android Studio. It is written in Kotlin and uses exp4j to evaluate expressions.

## Features

- Digit and decimal point keys
- Operators: `+`, `-`, `*`, `/` and `%` (modulo)
- Result preview below the expression, and an `=` key
- Backspace, clear (`C`) and all clear (`AC`)

## Screenshots

![image](https://user-images.githubusercontent.com/74137303/214009591-bf7c56eb-0ad7-498d-8343-0a69654aa18b.png)

## Tech stack

- Kotlin 1.7.20
- Android Gradle Plugin 7.3.1, Gradle 7.4
- View binding with XML layouts
- exp4j 0.4.8
- Material Components 1.7.0, AppCompat 1.5.1, ConstraintLayout 2.1.4

## Requirements

- Android Studio with Android SDK 32
- A JDK supported by Android Gradle Plugin 7.3 (JDK 11)
- A device or emulator running Android 7.0 (API 24) or later

## Getting started

1. Clone the repository:

   ```bash
   git clone https://github.com/mardiansyahgunting1314/Kalkulator.git
   ```

2. Open the `Kalkulator` folder in Android Studio.
3. Let Gradle sync, then run the `app` configuration.

## Project structure

```
app/src/main/
├── AndroidManifest.xml
├── java/com/arboy/kalkulator/
│   ├── MainActivity.kt          # Button handlers and display
│   └── CalculatorEngine.kt      # Expression state and evaluation
└── res/
    ├── layout/activity_main.xml # Display and keypad
    └── ...                      # Drawables, colors, themes
```

## Tests

Unit tests for the calculator logic are in `app/src/test`:

```bash
./gradlew testDebugUnitTest
```
