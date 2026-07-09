package br.com.sergio.desafioapi.models.request;

import com.fasterxml.jackson.annotation.JsonAlias;
import io.cucumber.core.internal.com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class ReserveBookRequest {

    @JsonAlias({"userID", "userId"})
    private String userId;
    private List<IsbnRequest> collectionOfIsbns;


    public ReserveBookRequest() {
    }


    public ReserveBookRequest(String userId, List<IsbnRequest> collectionOfIsbns) {
        this.userId = userId;
        this.collectionOfIsbns = collectionOfIsbns;
    }


    public String getUserId() {
        return userId;
    }


    public void setUserId(String userId) {
        this.userId = userId;
    }


    public List<IsbnRequest> getCollectionOfIsbns() {
        return collectionOfIsbns;
    }


    public void setCollectionOfIsbns(List<IsbnRequest> collectionOfIsbns) {
        this.collectionOfIsbns = collectionOfIsbns;
    }
}