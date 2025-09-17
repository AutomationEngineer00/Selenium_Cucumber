package com.org.web.TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/web",
        glue = {"com.yourcompany.web.stepdefinitions"},
        tags = "@web"
)
public class TestRunner {
}

