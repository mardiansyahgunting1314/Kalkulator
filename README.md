# Kalkula

A simple Android calculator for everyday sums. Works offline, open source, and no login.

> **About this project**
> This is the first app I developed, built as part of learning at a bootcamp. It is a learning project, so please double-check the results of important calculations.

## Screenshots

| Intro | Phone |
|---|---|
| <img src="docs/perkenalan.png" width="240" alt="Kalkula intro with the language choice"> | <img src="docs/ponsel.png" width="240" alt="Kalkula on a phone"> |

<img src="docs/tablet.png" width="640" alt="Kalkula on a landscape tablet, with the display on the left and the keys on the right">

## Features

- Add, subtract, multiply, divide and remainder (`%`)
- Live result while typing
- Short intro on first launch, available again from the About page
- Light and dark themes that follow the phone's setting
- Indonesian and English, chosen in the intro or on the About page
- Layouts for phones and tablets, portrait and landscape

The `%` key gives the remainder of a division, not a percentage. For example, `10 % 3` is `1`.

## Install

1. Download the latest APK from the [Releases](https://github.com/mardiansyahgunting1314/Kalkulator/releases) page.
2. Open the file on a phone or tablet with Android 7.0 or later.
3. Allow installs from unknown sources if asked.

New versions can be installed directly over v1.0.0.

## Build from source

Requires Android Studio with Android SDK 33 and JDK 11 or 17. Open this folder in Android Studio, wait for the Gradle sync to finish, then press **Run**. The app runs on Android 7.0 (API 24) and later.

To run the tests:

```bash
sh gradlew testDebugUnitTest
```

## Code structure

- `MainActivity.kt`: calculator keys and display
- `CalculatorEngine.kt`: input and calculation, kept separate from Android so it is easy to test
- `IntroActivity.kt` and `AboutActivity.kt`: the intro and the About page

## Built with

Kotlin 1.7.20, Android Gradle Plugin 7.3.1, XML layouts with View Binding, Material Components, and [exp4j](https://www.objecthunter.net/exp4j/) for evaluating expressions.

## Author

Created by [Mardiansyah Gunting](https://github.com/mardiansyahgunting1314).

## License

Open source under the MIT License. See [LICENSE](LICENSE).
