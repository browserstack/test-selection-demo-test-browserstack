package com.browserstack.sts.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/** Primary runner: all features. STS narrows this via the cucumber.features system property. */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:features",
        glue = "com.browserstack.sts",
        tags = "not @wip",
        plugin = {"pretty", "json:target/cucumber/primary.json", "junit:target/cucumber/primary.xml"})
public class PrimaryRunnerTest {
}
