package com.automationexercise.bdd.cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/** Yalnizca karantinadaki (known-issue) senaryolari calistirir. */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.automationexercise.bdd.cucumber",
        tags = "@known-issue",
        plugin = {"pretty", "html:target/cucumber-known-issue-report.html"}
)
public class CucumberKnownIssueRunner extends AbstractTestNGCucumberTests {
}
