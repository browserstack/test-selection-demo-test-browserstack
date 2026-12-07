package com.browserstack.sts.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Optional second runner for the multi-runner case (mvn test -Pmulti-runner).
 * Relative path + @shop tag only, so its scope overlaps the primary runner on shop features.
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.browserstack.sts",
        tags = "@shop",
        plugin = {"pretty", "json:target/cucumber/secondary.json"})
public class SecondaryRunnerTest {
}
