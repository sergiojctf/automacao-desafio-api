package br.com.sergio.desafioapi.models.request;

public class IsbnRequest {

    private String isbn;


    public IsbnRequest() {
    }


    public IsbnRequest(String isbn) {
        this.isbn = isbn;
    }


    public String getIsbn() {
        return isbn;
    }


    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}