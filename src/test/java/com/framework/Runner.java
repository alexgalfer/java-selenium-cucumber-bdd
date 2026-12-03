package com.framework;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@prueba")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.framework")
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, junit:target/test-results/junit.xml, io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
)
public class Runner {
}