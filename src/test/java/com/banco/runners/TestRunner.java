package com.banco.runners;

import org.junit.runner.RunWith;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import io.cucumber.junit.CucumberOptions;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features/login.feature",
    glue = "com.banco.stepdefinitions",
    plugin = {"pretty"}
)
public class TestRunner {
}
