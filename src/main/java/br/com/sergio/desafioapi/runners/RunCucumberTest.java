package br.com.sergio.desafioapi.runners;

import io.cucumber.junit.platform.engine.Cucumber;
import org.junit.platform.suite.api.ConfigurationParameter;

import static io.cucumber.junit.platform.engine.Constants.*;

@Cucumber
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "br.com.sergio.desafioapi")
@ConfigurationParameter(key = FEATURES_PROPERTY_NAME, value = "src/test/resources/features")
public class RunCucumberTest {

}