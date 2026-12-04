# Appium Cucumber Mobile UI Automation

Java 21, Appium 3, Cucumber 7, Maven, and the Page Object Model demonstrate Android and iOS UI automation against the public Sauce Labs sample application.

## Framework structure

- `src/test/resources/features` – BDD scenarios
- `src/test/java/framework/pages` – Page Object locators and actions
- `src/test/java/framework/core` – driver lifecycle, waits, and shared page behavior
- `src/test/java/framework/config` – platform-specific configuration
- `src/test/java/framework/hooks` – Appium setup and failure screenshots
- `src/test/java/framework/runners` – Cucumber JUnit Platform runner
- `target/cucumber-report.html` – HTML report after execution
- `target/screenshots` – screenshots captured on failed scenarios

## Covered scenarios

- Successful login (`@smoke`)
- Invalid credentials (`@smoke`)
- Logout (`@smoke`)
- Add the first product to the cart (`@regression`)

Credentials: `standard_user` / `secret_sauce`.

## Locator strategy

The Sauce Labs source defines React Native accessibility/test identifiers with a `test-` prefix. Android exposes these as `accessibilityLabel`; iOS exposes them as `testID`. The framework therefore uses stable `AppiumBy.accessibilityId(...)` values and centralizes all selectors in page classes:

- `test-Username`
- `test-Password`
- `test-LOGIN`
- `test-Error message`
- `test-PRODUCTS`
- `test-Menu`
- `test-LOGOUT`
- `test-ADD TO CART`
- `test-Cart`

Do not use fragile text or generated XPath selectors.

## Prerequisites

### Android

- JDK 21 and Maven
- Appium 3: `npm install -g appium appium-uiautomator2-driver`
- Android SDK/platform tools
- One running emulator or device
- `ANDROID_HOME` configured

### iOS (macOS required)

- Xcode and iOS Simulator
- Appium: `npm install -g appium appium-xcuitest-driver`
- Xcode command-line tools
- A simulator matching the configured name
- Simulator build extracted into `apps/iOS.Simulator.SauceLabs.Mobile.Sample.app.2.7.1.app`

## Setup

The public v2.7.1 builds are included or downloaded as follows:

- Android APK: `apps/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk`
- iOS simulator ZIP: `apps/iOS.Simulator.SauceLabs.Mobile.Sample.app.2.7.1.zip`

Extract the iOS ZIP before running iOS tests:

```text
Expand-Archive apps/iOS.Simulator.SauceLabs.Mobile.Sample.app.2.7.1.zip -DestinationPath apps
```

Start Appium:

```text
appium server --address 127.0.0.1 --port 4723
```

## Run

Android:

```text
mvn test -Dplatform=android
```

iOS:

```text
mvn test -Dplatform=ios
```

Run only smoke tests:

```text
mvn test -Dplatform=android -Dcucumber.filter.tags="@smoke"
```

Run only regression tests:

```text
mvn test -Dplatform=android -Dcucumber.filter.tags="@regression"
```

Configuration is in `src/test/resources/config/android.properties` and `ios.properties`. Java system properties and environment variables override values.

## Failure handling

- Scenarios are isolated by starting a fresh driver session for each scenario.
- `15` second visibility/clickability waits guard normal transitions.
- Failed scenarios attach PNG screenshots to Cucumber output and also save files to `target/screenshots`.
- The HTML and JSON reports are written to `target`.
- Appium logs can be captured with `appium --log target/appium.log`.

## Reliability and flakiness strategy

- Prefer accessibility IDs sourced from the application over coordinate or XPath selectors.
- Synchronize on screen elements rather than fixed sleeps.
- Reset application state in a fresh session; retries are not used as a substitute for diagnosing instability.
- Verify emulator/simulator availability and Appium driver health before CI runs.
- Run smoke tests first for fast feedback, then regression tests.
- Quarantine genuinely unstable environment-dependent tests only after capturing Appium logs and screenshots; do not hide repeated application defects with broad retries.

## AI usage

AI was used to:
- inspect the public sample application's source to derive stable test identifiers and credentials;
- choose Java/Maven because it has strong IDE, Cucumber, Appium, and CI support;
- structure POM separation and config-driven platform handling;
- identify failure artifacts and reliability safeguards.

No proprietary or confidential code or data was used.

## Sample output

After execution, Cucumber HTML and JSON reports are available at:

- `target/cucumber-report.html`
- `target/cucumber-report.json`

Failure screenshots are under `target/screenshots`. A live device/Appium server is required to produce a real run report in this environment.
