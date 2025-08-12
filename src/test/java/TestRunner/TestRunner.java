package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		    features = {"src/test/resources/Features/Flipkart.feature"},      // Path to feature files
		    glue = {"stepdefinitions","Hooks"},
		    		tags = "@tc003",// Package for step definitions and hooks
		    		plugin = {
		    		        "pretty",
		    		        "html:target/cucumber-html-report.html",
		    		        "json:target/cucumber.json",
		    		        "rerun:target/rerun.txt",
		    		        "TestRunner.CucumberExtentReportPlugin"
		    		       	    		    },
		    		dryRun=true, 
		    		monochrome = true

		)
		public class TestRunner extends AbstractTestNGCucumberTests {
		    // Empty class - the annotations drive the configuration
	}
