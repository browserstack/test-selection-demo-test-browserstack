# cucumber-junit4-sts-demo

Sample for Smart Test Selection (STS) on **Cucumber + JUnit 4** with the BrowserStack Java SDK (PTAAA-960).
Test cases mirror the `testng-automate` / `pytest-automate` branches (same 32 cases, same app areas).

## Layout
- `src/test/resources/features/<area>/*.feature` — 32 features, one per TestNG test class on `testng-automate`
  (auth, cart, checkout, hero, orderhistory, product, profile, scenarios), against
  [test-selection-demo-app-browserstack](https://github.com/browserstack/test-selection-demo-app-browserstack).
- `steps/` — step definitions ported from `BaseUiTest` and the TestNG tests.
- `runners/PrimaryRunnerTest` — `classpath:features`, tags `not @wip`, json/junit plugins.
- `runners/SecondaryRunnerTest` — relative path, `@shop` only; runs with `-Pmulti-runner`.

## Run (credentials from env only)
```bash
export BROWSERSTACK_USERNAME=... BROWSERSTACK_ACCESS_KEY=...
mvn test                                   # primary runner
mvn test -Pmulti-runner                    # both runners
mvn test -Dcucumber.version=7.2.3          # version matrix
mvn test -Dsurefire.forkCount=2 -Dsurefire.reuseForks=false
mvn test -Dbrowserstack-sdk.version=1.84.0 # pin SDK
```
Toggle STS via `testOrchestrationOptions.runSmartSelection.enabled` in `browserstack.yml`.
