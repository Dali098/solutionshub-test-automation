package org.example.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources",
        glue = "org.example.stepdefinitions",
        plugin = {"pretty", "html:target/cucumber-reports/cucumber.html"}
)
public class CucumberTest {
}