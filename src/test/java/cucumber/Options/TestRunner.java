package cucumber.Options;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/java/Features",
    plugin = {
        "pretty",
        "json:target/cucumber-reports/cucumber.json",   // ✅ standard path
        
    },
    glue = {"StepDefinitions", "Utils"}
)
public class TestRunner {

}
