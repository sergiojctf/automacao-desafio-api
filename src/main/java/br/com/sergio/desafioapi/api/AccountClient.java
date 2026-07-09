package br.com.sergio.desafioapi.api;

import br.com.sergio.desafioapi.models.request.CreateUserRequest;
import br.com.sergio.desafioapi.models.response.CreateUserResponse;
import io.restassured.http.ContentType;
import br.com.sergio.desafioapi.models.request.GenerateTokenRequest;
import br.com.sergio.desafioapi.models.response.GenerateTokenResponse;
import br.com.sergio.desafioapi.models.request.AuthorizedRequest;

import static io.restassured.RestAssured.given;

public class AccountClient {


    public CreateUserResponse createUser(CreateUserRequest request) {

        return given()
                .contentType(ContentType.JSON)
                .body(request)

                .when()
                .post("/Account/v1/User")

                .then()
                .statusCode(201)
                .extract()
                .as(CreateUserResponse.class);
    }

    public GenerateTokenResponse generateToken(GenerateTokenRequest request) {

        return given()
                .contentType(ContentType.JSON)
                .body(request)

                .when()
                .post("/Account/v1/GenerateToken")

                .then()
                .statusCode(200)
                .extract()
                .as(GenerateTokenResponse.class);
    }

    public boolean isAuthorized(AuthorizedRequest request){

        return given()
                .contentType(ContentType.JSON)
                .body(request)

                .when()
                .post("/Account/v1/Authorized")

                .then()
                .statusCode(200)
                .extract()
                .as(Boolean.class);

    }

    public CreateUserResponse getUserDetails(String userId, String token) {

        return given()
                .header(
                        "Authorization",
                        "Bearer " + token
                )

                .when()
                .get("/Account/v1/User/" + userId)

                .then()
                .statusCode(200)
                .extract()
                .as(CreateUserResponse.class);
    }

}