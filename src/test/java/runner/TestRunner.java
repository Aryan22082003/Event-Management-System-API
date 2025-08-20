package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"src/test/resources/features/Booking.feature"},
		glue = {"stepdefinitions"},
		tags = "@Positive",
		plugin = {"pretty", "html:target/cucumber-reports.html","io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
		monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
	
}
