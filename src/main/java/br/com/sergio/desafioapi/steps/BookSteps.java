package br.com.sergio.desafioapi.steps;

import br.com.sergio.desafioapi.api.AccountClient;
import br.com.sergio.desafioapi.api.BookClient;
import br.com.sergio.desafioapi.contexto.TestContext;
import br.com.sergio.desafioapi.models.request.CreateUserRequest;
import br.com.sergio.desafioapi.models.request.GenerateTokenRequest;
import br.com.sergio.desafioapi.models.request.IsbnRequest;
import br.com.sergio.desafioapi.models.request.ReserveBookRequest;
import br.com.sergio.desafioapi.models.response.BooksResponse;
import br.com.sergio.desafioapi.models.response.CreateUserResponse;
import br.com.sergio.desafioapi.models.response.GenerateTokenResponse;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BookSteps{

    private final TestContext testContext;
    private final BookClient bookClient;
    private final AccountClient accountClient;
    private CreateUserResponse userDetails;


    public BookSteps(TestContext testContext, AccountClient accountClient, CreateUserResponse userDetails) {
        this.testContext = testContext;
        this.accountClient = accountClient;
        this.userDetails = userDetails;
        this.bookClient = new BookClient();
    }

    private BooksResponse booksResponse;

    //CT004
    @When("os livros disponiveis sao consultados")
    public void osLivrosDisponiveisSaoConsultados() {
        booksResponse = bookClient.getBooks();
    }


    @Then("a lista de livros deve ser retornada com sucesso")
    public void aListaDeLivrosDeveSerRetornadaComSucesso() {
        assertFalse(booksResponse.getBooks().isEmpty());
    }

    //CT005
    @Given("que o usuario esta autenticado")
    public void queOUsuarioEstaAutenticado() {
        CreateUserRequest createUserRequest = new CreateUserRequest("sergio" + System.currentTimeMillis(),"Teste@123");
        CreateUserResponse createUserResponse = accountClient.createUser(createUserRequest);
        testContext.getScenarioContext().setUserId(createUserResponse.getUserId());
        testContext.getScenarioContext().setUsername(createUserResponse.getUsername());
        GenerateTokenRequest tokenRequest = new GenerateTokenRequest(createUserRequest.getUserName(), createUserRequest.getPassword());
        GenerateTokenResponse tokenResponse = accountClient.generateToken(tokenRequest);
        testContext.getScenarioContext().setToken(tokenResponse.getToken());
    }

    @When("dois livros sao reservados para o usuario")
    public void doisLivrosSaoReservadosParaOUsuario() {
        booksResponse = bookClient.getBooks();
        String isbn1 = booksResponse.getBooks().get(0).getIsbn();
        String isbn2 = booksResponse.getBooks().get(1).getIsbn();
        ReserveBookRequest request = new ReserveBookRequest(testContext.getScenarioContext()
                .getUserId(), Arrays.asList(new IsbnRequest(isbn1), new IsbnRequest(isbn2)));
        bookClient.reserveBooks(testContext.getScenarioContext().getToken(), request);
        testContext.getScenarioContext().addBookIsbn(isbn1);
        testContext.getScenarioContext().addBookIsbn(isbn2);
    }

    @Then("os livros devem ser adicionados ao perfil do usuario")
    public void osLivrosDevemSerAdicionadosAoPerfilDoUsuario() {
        CreateUserResponse userDetails =
                accountClient.getUserDetails(testContext.getScenarioContext().getUserId(), testContext.getScenarioContext().getToken());
        assertEquals(2, userDetails.getBooks().size());
    }

    //CT006
    @Given("que o usuario possui livros reservados")
    public void queOUsuarioPossuiLivrosReservados() {
        CreateUserRequest createUserRequest = new CreateUserRequest("sergio" + System.currentTimeMillis(),"Teste@123");
        CreateUserResponse createUserResponse = accountClient.createUser(createUserRequest);
        testContext.getScenarioContext().setUserId(createUserResponse.getUserId());
        testContext.getScenarioContext().setUsername(createUserResponse.getUsername());

        GenerateTokenRequest tokenRequest = new GenerateTokenRequest(createUserRequest.getUserName(), createUserRequest.getPassword());
        GenerateTokenResponse tokenResponse = accountClient.generateToken(tokenRequest);
        testContext.getScenarioContext().setToken(tokenResponse.getToken());

        booksResponse = bookClient.getBooks();
        String isbn1 = booksResponse.getBooks().get(0).getIsbn();
        String isbn2 = booksResponse.getBooks().get(1).getIsbn();
        ReserveBookRequest request = new ReserveBookRequest(testContext.getScenarioContext()
                .getUserId(), Arrays.asList(new IsbnRequest(isbn1), new IsbnRequest(isbn2)));
        bookClient.reserveBooks(testContext.getScenarioContext().getToken(), request);
    }

    @When("os detalhes do usuario sao consultados")
    public void osDetalhesDoUsuarioSaoConsultados() {
        userDetails = accountClient.getUserDetails(testContext.getScenarioContext().getUserId(), testContext.getScenarioContext().getToken());
    }

    @Then("os livros reservados devem ser exibidos no perfil")
    public void osLivrosReservadosDevemSerExibidosNoPerfil() {
        assertEquals(2, userDetails.getBooks().size());
    }
}