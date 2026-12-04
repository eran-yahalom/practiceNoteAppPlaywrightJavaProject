# Project Setup & Execution Guide (From Scratch)

This guide explains how to install, configure, and run the **Notes UI & API Automation Project** (Java, Playwright, Maven, TestNG, Cucumber, Lombok, Allure) from scratch on macOS.

## 1. Prerequisites & Tools

### Managed via Maven (`pom.xml`)

You do **not** need to install **Cucumber**, **TestNG**, **Lombok**, or **Playwright Java** manually via Homebrew—Maven downloads and resolves them from `pom.xml` automatically when building or running tests.

### Installed via Homebrew (macOS)

1. **Homebrew**

   ```bash
   /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
   ```

2. **Java (JDK 21 recommended)**

   ```bash
   brew install openjdk@21
   sudo ln -sfn /opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk /Library/Java/JavaVirtualMachines/openjdk-21.jdk
   java -version
   /usr/libexec/java_home -V
   ```

    * **Typical Java `JAVA_HOME` path (Apple Silicon):**
      `/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home`

    * *(On Intel macOS, Homebrew paths typically begin with `/usr/local` instead of `/opt/homebrew`.)*

3. **Apache Maven**

   ```bash
   brew install maven
   mvn -version
   ```

    * **Typical Maven binary location (Apple Silicon):** `/opt/homebrew/bin/mvn`

4. **Allure CLI**

   ```bash
   brew install allure
   allure --version
   ```

5. **Playwright Browsers**

   Playwright Java can download browser binaries on first execution, or you can install them explicitly via Maven:

   ```bash
   mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
   ```

   *(Optional system dependencies: `mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install-deps"`)*

## 2. Step-by-Step Installation from Scratch

1. **Clone the repository and navigate to the project directory**

   ```bash
   git clone https://github.com/eran-yahalom/practiceNoteAppPlaywrightJavaProject.git
   cd practiceNoteAppPlaywrightJavaProject
   ```

2. **Configure shell environment variables (`~/.zshrc`)**

   ```bash
   cat << 'EOF' >> ~/.zshrc

   export JAVA_HOME=$(/usr/libexec/java_home -v 21 2>/dev/null || /usr/libexec/java_home)
   export PATH="$JAVA_HOME/bin:/opt/homebrew/bin:$PATH"
   EOF

   source ~/.zshrc
   ```

3. **Configure the project configuration file** (see Section 3).

4. **Download Maven dependencies and compile test sources**

   ```bash
   mvn clean test-compile
   ```

5. **Configure IntelliJ IDEA**

    * Open the repository root folder in IntelliJ IDEA.
    * Set **Project SDK** to **Java 21** (`File` -> `Project Structure` -> `Project`).
    * Verify **Maven** uses your installed Maven distribution (`Settings` -> `Build, Execution, Deployment` -> `Build Tools` -> `Maven`).

## 3. Configuration File Setup (Swagger & Notes API)

* **Swagger / API Documentation URL:**
  `https://practice.expandtesting.com/notes/api/api-docs/#/Notes/delete_notes__id_`

* **Notes API Base URL:**
  `https://practice.expandtesting.com/notes/api`

Open your configuration file under `src/test/resources/configurations/` (for example, `config.properties`) and enter the base API URL, Swagger URL, UI URL, and runtime options:

```properties
# Notes REST API Base URL (from Swagger: https://practice.expandtesting.com/notes/api/api-docs/#/Notes/delete_notes__id_)
api.base.url=https://practice.expandtesting.com/notes/api
swagger.url=https://practice.expandtesting.com/notes/api/api-docs/#/Notes/delete_notes__id_

# Notes UI Base URL
base.url=https://practice.expandtesting.com/notes/app

# Execution defaults
headless=true
browser=chromium
```

*(Adjust property keys such as `api.base.url` / `base.url` if `ConfigReader` uses different property names.)*

## 4. Terminal Execution Commands

Run all commands below from the project root directory (`practiceNoteAppPlaywrightJavaProject`).

### Without Allure

* **Run full test suite:**

  ```bash
  mvn clean test
  ```

* **Run tests by Cucumber tag / label (replace `@CRUD` with your target tag):**

  ```bash
  mvn clean test -Dcucumber.filter.tags="@CRUD"
  ```

* **Run a specific TestNG runner or test class:**

  ```bash
  mvn clean test -Dtest=TestRunner
  ```

### With Allure

Ensure Allure results are written to `target/allure-results` via your Allure / Cucumber / TestNG listener configuration.

* **Run full test suite and serve Allure report:**

  ```bash
  mvn clean test && allure serve target/allure-results
  ```

* **Run specific tag / label and serve Allure report:**

  ```bash
  mvn clean test -Dcucumber.filter.tags="@CRUD" && allure serve target/allure-results
  ```

* **Generate static Allure HTML report into `target/allure-report`:**

  ```bash
  allure generate target/allure-results -o target/allure-report --clean
  ```

  *(Open an existing report later with `allure open target/allure-report`.)*

## 5. Troubleshooting

* **Unexpected Java version:** Run `java -version` and confirm `JAVA_HOME` points to `openjdk@21`.
* **Missing Playwright browsers:** Run `mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"`.
* **Configuration values not loaded:** Confirm the file resides under `src/test/resources/configurations/` and the property keys match `ConfigReader`.
