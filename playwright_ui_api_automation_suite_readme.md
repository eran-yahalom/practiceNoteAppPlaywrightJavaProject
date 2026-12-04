# Playwright UI & API Automation Suite

Test automation suite built with **Java 17**, **Microsoft Playwright**, **REST Assured**, **Cucumber 7**, **TestNG**, and **Maven**, with failure reporting and attachments in **Allure**.

Place this `README.md` file at the root of your project directory right next to `pom.xml` and `testRunner.xml`.

---

## Tech Stack & Dependencies in `pom.xml`

All project dependencies and plugins are managed in `pom.xml`:

* **Java & Maven:** Java 17 (`maven.compiler.source` / `maven.compiler.target` = `17`), `maven-surefire-plugin` (`3.2.5`) bound to `testRunner.xml`.
* **UI Automation:** `com.microsoft.playwright:playwright` (`1.49.0`).
* **API Automation:** `io.rest-assured:rest-assured` (`5.4.0`) and `com.fasterxml.jackson.core:jackson-databind` (`2.15.2`).
* **Cucumber & TestNG:** `io.cucumber:cucumber-java` (`7.16.1`), `io.cucumber:cucumber-testng` (`7.16.1`), `org.testng:testng` (`7.9.0`).
* **Allure & AspectJ:** `io.qameta.allure:allure-bom` (`2.29.1`), `io.qameta.allure:allure-cucumber7-jvm`, `io.qameta.allure:allure-testng`, and `org.aspectj:aspectjweaver` (`1.9.22.1`) configured as `-javaagent` in `maven-surefire-plugin`.
* **Supporting Libraries:** `com.github.javafaker:javafaker` (`1.0.2`), `org.projectlombok:lombok` (`1.18.38`), `ch.qos.logback:logback-classic` (`1.4.14`).

---

## Step-by-Step: What to Install via Brew / Terminal (How and When)

### Step 1: Install Homebrew (macOS package manager)
* **When:** Before installing CLI tools on macOS if `brew` is not yet installed.
* **How:**
  ```bash
  /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
  brew --version
  ```

### Step 2: Install Java 17 and Maven via Homebrew
* **When:** Before compiling or running Maven builds if Java 17 or `mvn` is not installed.
* **How:**
  ```bash
  brew install openjdk@17 maven
  java -version
  mvn -version
  ```

### Step 3: Install Allure CLI via Homebrew
* **When:** Once per machine before running `allure serve` or `allure generate` from the terminal.
* **How:**
  ```bash
  brew install allure
  allure --version
  ```

### Step 4: Navigate to Project Root & Verify Dependencies
* **When:** After cloning/opening the project or after updating `pom.xml`.
* **How:**
  ```bash
  cd /path/to/your/project
  ls -la pom.xml testRunner.xml
  mvn clean test-compile
  ```

### Step 5: Install Playwright Browser Binaries
* **When:** Once after initial setup or after upgrading `playwright` in `pom.xml`.
* **How:**
  ```bash
  mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
  ```

---

## Step-by-Step: How to Configure

### Step 1: Enable Allure Plugin in Cucumber Options
1. Open your runner class (such as `APINegativeLauncher` or other launchers under `src/test/java/launchers`).
2. Include `io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm` in `@CucumberOptions` `plugin`:
   ```java
   plugin = {
       "pretty",
       "html:target/cucumber-ui-reports.html",
       "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
   }
   ```

### Step 2: Configure Allure Results Directory
1. Create or open `src/test/resources/allure.properties`.
2. Add:
   ```properties
   allure.results.directory=target/allure-results
   ```
   *(If omitted, Allure may write to `./allure-results` at the project root.)*

### Step 3: Verify Lifecycle Hooks & Cleanup Order (`AppHooks`)
1. Keep `@After` execution order in `AppHooks`:
   * `order = 30`: Clean up created notes safely (`safeDeleteNote`).
   * `order = 22`: Attach `TestContext` failure details to Allure when `scenario.isFailed()`.
   * `order = 20`: Quit Playwright driver (`DriverFactory.quitDriver()`) on `@ui` scenarios.
   * `order = 10`: Clear `TestContext` (`TestContext.clear()`).

### Step 4: Configure Parallelism (`testRunner.xml` & Launchers)
1. In `testRunner.xml`, configure `parallel`, `thread-count`, `data-provider-thread-count`, `configfailurepolicy="continue"`, and `preserve-order="false"` on `<suite>` / `<test>`.
2. In your launcher class, set `@DataProvider(parallel = true)` on `scenarios()` when running scenarios/examples in parallel.

---

## Step-by-Step: How to Run from Terminal with Allure

> Always run from the project root directory containing `pom.xml`. Use `;` instead of `&&` between `mvn` and `allure serve` so Allure still opens even when tests fail (`BUILD FAILURE`).

### Step 1: Run Only a Specific Tag (`@apiNegativeTests`) with Allure
```bash
mvn clean test -Dtest=APINegativeLauncher -Dcucumber.filter.tags="@apiNegativeTests" ; allure serve target/allure-results
```
*(Use `allure-results` if results are generated at the project root rather than `target/allure-results`.)*

### Step 2: Run All Tests (`testRunner.xml`) with Allure
```bash
mvn clean test ; allure serve target/allure-results
```

### Step 3: Run Only UI Tests with Allure
```bash
mvn clean test -Dtest=UILauncher -Dcucumber.filter.tags="@ui" ; allure serve target/allure-results
```

### Step 4: Run Only API Tests with Allure
```bash
mvn clean test -Dcucumber.filter.tags="@api" ; allure serve target/allure-results
```

### Step 5: Run Only E2E Tests with Allure
```bash
mvn clean test -Dcucumber.filter.tags="@e2e" ; allure serve target/allure-results
```

### Step 6: Generate a Static Allure Report Folder (Optional)
```bash
allure generate target/allure-results --clean -o target/allure-report
```

---

## Step-by-Step: Bash Runner Script (`run-allure.sh`)

### Step 1: Create `run-allure.sh` in the Project Root
Save the following script as `run-allure.sh` at the root of the project:

```bash
#!/usr/bin/env bash
set -u

cd "$(dirname "$0")" || exit 1

MODE="${1:-all}"
TAG="${2:-}"
LAUNCHER="${3:-}"
RESULTS_DIR="${ALLURE_RESULTS_DIR:-target/allure-results}"

CMD=(mvn clean test)

case "$MODE" in
  all)
    ;;
  tag)
    if [[ -z "$TAG" ]]; then
      echo "Usage: ./run-allure.sh tag \"@yourTag\" [LauncherClassName]"
      exit 1
    fi
    [[ -n "$LAUNCHER" ]] && CMD+=("-Dtest=$LAUNCHER")
    CMD+=("-Dcucumber.filter.tags=$TAG")
    ;;
  ui)
    CMD+=("-Dtest=${LAUNCHER:-UILauncher}" "-Dcucumber.filter.tags=${TAG:-@ui}")
    ;;
  api)
    CMD+=("-Dtest=${LAUNCHER:-APINegativeLauncher}" "-Dcucumber.filter.tags=${TAG:-@apiNegativeTests}")
    ;;
  e2e)
    [[ -n "$LAUNCHER" ]] && CMD+=("-Dtest=$LAUNCHER")
    CMD+=("-Dcucumber.filter.tags=${TAG:-@e2e}")
    ;;
  *)
    echo "Unknown mode: $MODE (use: all | tag | ui | api | e2e)"
    exit 1
    ;;
esac

echo "Running: ${CMD[*]}"
"${CMD[@]}"

if [[ ! -d "$RESULTS_DIR" && -d "allure-results" ]]; then
  RESULTS_DIR="allure-results"
fi

allure serve "$RESULTS_DIR"
```

### Step 2: Make It Executable & Run
```bash
chmod +x run-allure.sh
./run-allure.sh tag "@apiNegativeTests" APINegativeLauncher
./run-allure.sh all
./run-allure.sh ui
./run-allure.sh api
./run-allure.sh e2e
```

---

## Assumptions & Design Decisions

* **Thread-Isolated State (`TestContext`):** Runtime state (`authToken`, `userEmail`, `userId`, `noteId`, created note IDs, error status/message) is kept per thread (`ThreadLocal`) and reset in `@After(order = 10)` to prevent cross-test interference during parallel execution.
* **Idempotent Cleanup:** `safeDeleteNote` runs in `@After(order = 30)` before teardown so test data is cleaned up safely without failing if an item was never created or already deleted.
* **Multi-Launcher Suite vs. CLI Filtering:** `testRunner.xml` coordinates TestNG Cucumber launcher classes (`parallel="classes"`), while `-Dcucumber.filter.tags` and `-Dtest` allow targeted runs from terminal or CI.
* **Allure After Failures:** Invoking `allure serve` after `mvn clean test` ensures failed scenarios and `TestContext` failure attachments are still inspectable in the report.