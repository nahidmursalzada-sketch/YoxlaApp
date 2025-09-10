package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/features",
        glue = {"stepDefinition", "config"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/html/CucumberTestReport.html"
        },
        monochrome = false,
        tags = "@UsageRules"
)

public class UsageRulesRunner {
}
