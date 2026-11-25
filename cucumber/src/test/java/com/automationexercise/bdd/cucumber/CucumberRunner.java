package com.automationexercise.bdd.cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/** Karantina (known-issue) disindaki butun senaryolari calistirir. */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.automationexercise.bdd.cucumber",
        tags = "not @known-issue",
        plugin = {"pretty", "html:target/cucumber-report.html"}
)
public class CucumberRunner extends AbstractTestNGCucumberTests {
}
