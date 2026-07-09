package br.com.sergio.desafioapi.config;

import io.restassured.RestAssured;

public class RestAssuredConfig {

    public static void setup() {

        RestAssured.baseURI = ConfigReader.getProperty("base.url");

    }

}