package br.com.sergio.desafioapi.hooks;

import br.com.sergio.desafioapi.config.RestAssuredConfig;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setup() {
        RestAssuredConfig.setup();
    }

}