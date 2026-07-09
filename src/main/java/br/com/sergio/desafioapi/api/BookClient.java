package br.com.sergio.desafioapi.api;

import br.com.sergio.desafioapi.models.request.ReserveBookRequest;
import br.com.sergio.desafioapi.models.response.BooksResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BookClient {


    public BooksResponse getBooks() {

        return given()
                .contentType(ContentType.JSON)

                .when()
                .get("/BookStore/v1/Books")

                .then()
                .statusCode(200)
                .extract()
                .as(BooksResponse.class);
    }

    public Response reserveBooks(String token, ReserveBookRequest request) {

        return given()
                .header(
                        "Authorization",
                        "Bearer " + token
                )
                .contentType(ContentType.JSON)
                .body(request)

                .when()
                .post("/BookStore/v1/Books")

                .then()
                .statusCode(201)
                .extract()
                .response();

    }

}