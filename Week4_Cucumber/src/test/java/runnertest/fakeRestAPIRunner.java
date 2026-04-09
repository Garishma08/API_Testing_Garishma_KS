package runnertest;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="./src/test/java/feature/FakeRestAPI.feature",
		glue="stepdefinition",
		plugin= {"pretty","html:target/report.html"},
		monochrome=true)


public class fakeRestAPIRunner extends AbstractTestNGCucumberTests {

}