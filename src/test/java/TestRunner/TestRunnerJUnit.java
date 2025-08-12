package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = {"src/test/resources/Features/Flipkart.feature"},   // Your .feature file path
    glue = {"stepdefinitions","Hooks"},                   // Step definitions + hooks
    tags = "@smoke",                              // Run specific tagged scenarios
    plugin = {
        "pretty",
        "html:target/junit-cucumber-html-report.html",
        "json:target/junit-cucumber.json",
        "rerun:target/junit-rerun.txt"
    },
    monochrome = true
)
public class TestRunnerJUnit {
    // No code required – JUnit will pick up the config
}
