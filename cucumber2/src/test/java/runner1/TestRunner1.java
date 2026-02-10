package runner1;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
	    features = "src/test/resources/cucumber1.feature",
	    glue = {"stepdefination1", "hooks"},
	    plugin = {"pretty", "html:target/cucumber-report.html"},
	    monochrome = true
	)
public class TestRunner1 {
}
