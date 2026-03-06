package Stepdefinitation;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;


@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/Features",glue= {"Stepdefinitation"},
plugin = {"pretty", "html:target/HTMLREPORTS.html",
		  "pretty", "json:target/report.json",
		  "pretty", "junit:target/report.xml"},
tags = "@smoketest"
		
		) 
public class runner {

}
