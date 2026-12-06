# RetailFlow Commerce Platform Automation Initiative

Automated test framework for the RetailFlow Commerce Platform, built with Serenity BDD, Selenium WebDriver, Cucumber, Java 21, Maven and JUnit 4. The application under test is <https://www.saucedemo.com>.

The framework follows the *Automation Framework Design & Architecture* document, and every scenario traces back to the *Requirements Traceability Matrix* (RTM).

## Build status

The framework was built in four stages. All 16 in-scope RTM scenarios are implemented.

| Stage | Scope | Scenarios | Status |
| --- | --- | --- | --- |
| 1 | Foundation and login slice | CUJ-003, IDV-001, EHR-001, EHR-002 | Delivered |
| 2 | Catalogue and cart | BRV-001 to BRV-006, CUJ-002 | Delivered |
| 3 | Checkout and order completion | IDV-002 to IDV-004, EHR-003, CUJ-001 | Delivered |
| 4 | Packaging | Jenkinsfile, smoke filtering via tags | Delivered |

Non-functional scenarios (NFV-001 to NFV-004) are out of scope for this build.

## Prerequisites

- Java 21
- Maven 3.9 or later
- Google Chrome (Selenium Manager downloads the matching driver automatically)

## Running the tests

```bash
# Run every scenario and generate the Serenity report
mvn clean verify

# Run only the smoke scenarios
mvn clean verify -Dcucumber.filter.tags="@smoke"

# Run by requirement or scenario ID
mvn clean verify -Dcucumber.filter.tags="@REQ-001"
mvn clean verify -Dcucumber.filter.tags="@CUJ-003"

# Headless, for CI agents
mvn clean verify -Denvironment=ci

# Another browser
mvn clean verify -Dwebdriver.driver=firefox
```

The Serenity report is written to `target/site/serenity/index.html`.

## Project structure

```
src/test
├── java
│   ├── retailflow
│   │   ├── RunAllTests.java        JUnit runner: all features, filter with tags
│   │   ├── pages                   Page Layer: elements and UI interactions
│   │   ├── stepLib
│   │   │   ├── actions             Action Layer: reusable business interactions
│   │   │   └── checks              Check Layer: reusable validations
│   │   └── steps                   Step Definition Layer: Cucumber glue
│   ├── common                      Shared components: hooks, test data access
│   └── utils                       Helpers: JSON data loader
└── resources
    ├── serenity.conf               Browser, timeouts, environments
    ├── drivers                     Optional manually managed drivers
    ├── features                    Feature Layer, grouped by test category
    └── testdata                    users.json, customers.json, messages.json
```

Dependencies flow in one direction: features call step definitions, step definitions call actions and checks, and actions and checks call page objects. Step definitions contain no browser logic, and page objects contain no assertions.

## Traceability

Every scenario carries two kinds of tag:

| Tag | Meaning | Example |
| --- | --- | --- |
| Scenario ID | The scenario ID defined in the RTM | `@CUJ-003` |
| Requirement ID | Each business requirement the scenario covers, as listed in the RTM | `@REQ-001` |

Scenarios are named after their RTM title and carry no ID in the name. Where one scenario outline covers several RTM scenarios, each `Examples` block is tagged with its own scenario ID. Suite tags (`@smoke`, `@regression`) select what runs.

Serenity shows all tags in the report, so results can be filtered by requirement or scenario. The tags are a convention, and the framework does not enforce them while tests run.

## Test data

- `testdata/users.json`: valid credentials, referenced by key such as `"standard"`
- `testdata/customers.json`: checkout details, referenced by key such as `"default"`
- `testdata/messages.json`: expected application messages, referenced by key such as `"locked_out_user"`

Scenarios that test invalid input state their input values in the feature file, because those values are the point of the test.

## Reporting

`serenity.conf` takes screenshots before and after each step (`serenity.take.screenshots = BEFORE_AND_AFTER_EACH_STEP`). Each Gherkin step appears in the report with its screenshots.

## Continuous integration (Jenkins)

The `Jenkinsfile` is a declarative pipeline with two stages:

1. **Tests**: `mvn clean verify -Denvironment=ci` (headless Chrome), with optional filtering. A failing scenario marks the build unstable instead of failed, so the next stage still runs.
2. **Publish Serenity Report**: copies the report to `/var/lib/jenkins/serenity-reports/<job>/<build>` and puts its link in the build description. It runs only on a Linux agent and only when a report was produced, and it keeps the latest 10 reports per job.

Build parameters:

| Parameter | Purpose |
| --- | --- |
| `CUCUMBER_TAGS` | Cucumber tag expression, for example `@smoke`, `@REQ-004` or `@BRV-003 or @CUJ-002`. Empty runs every scenario |
| `BROWSER` | `chrome` or `firefox`, passed as `-Dwebdriver.driver` |

Settings in the `environment` block of the `Jenkinsfile`:

| Variable | Purpose |
| --- | --- |
| `MAVEN_OPTS` | Heap for the Maven JVM (`-Xmx512m`, sized for a small instance) |
| `REPORTS_DIR` | Folder nginx serves under `/serenity-reports` |
| `REPORT_BASE_URL` | Public address of that folder, used for the link in the build description |
| `REPORTS_TO_KEEP` | Reports kept per job. Keep it equal to `numToKeepStr` in the `buildDiscarder` option |

Set up on the Jenkins side:
- Tools named `java_21` and `Maven_3.8.1` in Global Tool Configuration (or change the names in the `tools` block).
- The Timestamper plugin, which is part of the recommended plugin set.
- Chrome installed on the agent. Selenium Manager downloads the matching driver.
- A job name without spaces, because it becomes part of the report address.

`target/site/serenity` is also archived with each build as a fallback.

## Continuous integration (GitHub Actions)

The workflow in `.github/workflows/retailflow-tests.yml` runs the same suite on GitHub's own machines, so no server is needed. It is started manually: open the **Actions** tab, choose **RetailFlow Tests**, press **Run workflow**, fill in the inputs and run it.

| Input | Meaning |
| --- | --- |
| `cucumber_tags` | Cucumber tag expression, for example `@smoke`, `@REQ-004` or `@BRV-003 or @CUJ-002`. Empty runs every scenario |
| `browser` | `chrome`, `firefox` or `edge`, passed as `-Dwebdriver.driver` |
| `publish_report` | When ticked, also publishes the report to the `gh-pages` branch under `docs/runs/<run number>/` and keeps the latest 10 |

Each run adds a result summary to the run page and uploads the Serenity report as an artifact, kept for 30 days. Publishing needs GitHub Pages set to the `gh-pages` branch and the `/docs` folder, and a public repository or a paid GitHub plan.

## Running in IntelliJ IDEA

Maven (`mvn clean verify`) is the reference way to run the suite. To run and debug from the IDE:

1. Use JDK 21 as the Project SDK and as the Module SDK (Project Structure). IntelliJ 2022.3 predates Java 21 and shows language level 19 for the module, which is expected.
2. In Settings, Build Tools, Maven, Runner, set the JRE to JDK 21 and leave "Delegate IDE build/run actions to Maven" unticked.
3. Edit the Cucumber Java run configuration template (Run, Edit Configurations, Edit configuration templates):

| Field | Value |
| --- | --- |
| Main class | `io.cucumber.core.cli.Main` |
| Glue | `retailflow.steps common` |
| Program arguments | `--plugin org.jetbrains.plugins.cucumber.java.run.CucumberJvm5SMFormatter --plugin io.cucumber.core.plugin.SerenityReporterParallel` |
| Use classpath of module | `retailflow-automation` |

The first plugin feeds IntelliJ's results tree and the second records the Serenity report and screenshots. Add `--tags "@CUJ-001"` to the program arguments to run by tag, or `-Denvironment=ci` to the VM options to run headless. Alternatively, right-click `RunAllTests` and choose Run or Debug.

Keep the project outside OneDrive: it can lock the `target` folder during `mvn clean`.

## Adding a scenario

1. Add the scenario to the feature file for its category, tagged with its RTM scenario ID and requirement ID(s).
2. Reuse an existing step where one fits. Otherwise add a step definition in `retailflow/steps` that delegates to an action or check.
3. Add page elements to the relevant page object, a business interaction to an action class, or a validation to a check class.
