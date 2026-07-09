package br.com.sergio.desafioapi.models.response;

import java.util.List;

public class BooksResponse {

    private List<BookResponse> books;


    public BooksResponse() {
    }


    public List<BookResponse> getBooks() {
        return books;
    }


    public void setBooks(List<BookResponse> books) {
        this.books = books;
    }
}