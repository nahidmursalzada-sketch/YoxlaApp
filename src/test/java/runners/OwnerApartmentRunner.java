package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/features",
        glue = {"stepDefinition", "config"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/html/CucumberTestReport.html"
        },
        monochrome = false,
        tags = "@OwnerApartment"
)
public class OwnerApartmentRunner {
}
