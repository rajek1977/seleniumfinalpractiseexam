package selefour.seleniumfourth.CucumberOptions;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
		   plugin={"pretty","html:target/cucumber/report.html",
				   "json:target/cucumber/report.json",
				   "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				   "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
		   features={"C:\\Rajesh\\spring\\workspaces\\seleniumfourthagain\\seleniumfourth\\src\\test\\resources\\selefour\\seleniumfourth"},
		   glue={"selefour.seleniumfourth.stepdifinitions"},
		   monochrome=true,
		   stepNotifications=true
				   
		)


public class TestRunner {

}
