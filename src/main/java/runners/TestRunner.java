package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Cucumber TestNG runner for executing feature files.
 * Configures feature and step definition locations, plugins, and output format.
 */
@CucumberOptions(
        features = "src/test/features",
        glue = {"stepDefinitions"},
        plugin = {"pretty", "html:target/report.html"},
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
        // No additional code needed; configuration is handled by annotations.
}
