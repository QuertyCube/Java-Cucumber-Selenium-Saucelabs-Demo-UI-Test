# UI Automation Test Suite for Saucelabs DemoApp

This project is an automated test suite for a Saucelabs DemoApp - a shopping app using Appium, Selenium, Cucumber, and TestNG.

## Prerequisites

- **Java JDK 11+**
- **Maven**
- **Node.js & npm** (for Appium)
- **Appium Server**
- **Android Emulator or Device**

## Setup Instructions

1. **Clone the repository**

   - Using GitHub CLI:
     ```sh
     gh repo clone QuertyCube/Java-Cucumber-Selenium-Saucelabs-Demo-UI-Test
     cd Java-Cucumber-Selenium-Saucelabs-Demo-UI-Test
     ```
2. **Install dependencies**
   Maven will handle Java dependencies automatically.

   ```sh
   mvn clean install -DskipTests
   ```
3. **Install Appium globally**

   ```sh
   npm install -g appium
   ```
4. **Start Appium server**

   ```sh
   appium
   ```
5. **Configure Android emulator/device**

   - Ensure an emulator/device is running and accessible at `http://127.0.0.1:4723`.
   - **Setup device in `DriverFactory.java`:**
     - Open `src/main/java/utils/DriverFactory.java`.
     - Edit the following lines to match your device/emulator:
       ```java
       caps.setCapability("deviceName", "Pixel8"); // Change to your device/emulator name
       caps.setCapability("platformVersion", "14"); // Change to your Android version
       ```
     - Save the file after editing.

## Running Tests

- To run all tests:
  ```sh
  mvn test
  ```

## Result Test

https://github.com/user-attachments/assets/66197829-c08e-4811-b88b-4bbb527a4ce4



## Project Structure

- `src/main/java/pages/` - Page Object classes
- `src/main/java/objectRepository/` - UI element locators
- `src/main/java/stepDefinitions/` - Cucumber step definitions
- `src/main/java/runners/` - Test runner classes
- `src/test/features/` - Cucumber feature files
- `apk/` - Android app APK

## Tools Used

- **Appium**: Mobile automation
- **Selenium**: WebDriver for UI automation
- **Cucumber**: BDD test framework
- **TestNG**: Test execution and reporting

## Notes

- Update device and app configuration in `DriverFactory.java` as needed.
- Test reports are generated in `target/report.html`.
- For troubleshooting, check the Appium server logs and device/emulator status.

## Troubleshooting Common Issues

- **Appium server not starting**: Ensure Node.js and Appium are installed correctly. Try reinstalling Appium.
- **Emulator not found**: Make sure the Android Emulator is running. Check AVD Manager in Android Studio.
- **Device not recognized**: If using a physical device, ensure USB debugging is enabled and the device is connected properly.
