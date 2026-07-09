package br.com.sergio.desafioapi.contexto;

import com.fasterxml.jackson.annotation.JsonAlias;
import io.cucumber.core.internal.com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class ScenarioContext {

    @JsonAlias({"userID", "userId"})
    private String userId;
    private String username;
    private String token;

    public boolean isAuthorized() {
        return authorized;
    }

    public void setAuthorized(boolean authorized) {
        this.authorized = authorized;
    }

    private boolean authorized;

    private List<String> booksIsbn = new ArrayList<>();


    public String getUserId() {
        return userId;
    }


    public void setUserId(String userId) {
        this.userId = userId;
    }


    public String getUsername() {
        return username;
    }


    public void setUsername(String username) {
        this.username = username;
    }


    public String getToken() {
        return token;
    }


    public void setToken(String token) {
        this.token = token;
    }


    public List<String> getBooksIsbn() {
        return booksIsbn;
    }


    public void addBookIsbn(String isbn) {
        this.booksIsbn.add(isbn);
    }

    public void clearBooks() {
        this.booksIsbn.clear();
    }

}