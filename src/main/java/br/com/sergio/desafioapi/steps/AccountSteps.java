package br.com.sergio.desafioapi.steps;

import br.com.sergio.desafioapi.contexto.TestContext;
import br.com.sergio.desafioapi.models.request.AuthorizedRequest;
import br.com.sergio.desafioapi.models.request.GenerateTokenRequest;
import br.com.sergio.desafioapi.models.response.CreateUserResponse;
import br.com.sergio.desafioapi.models.response.GenerateTokenResponse;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import br.com.sergio.desafioapi.api.AccountClient;
import br.com.sergio.desafioapi.contexto.ScenarioContext;
import br.com.sergio.desafioapi.models.request.CreateUserRequest;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccountSteps {

    private final TestContext testContext;
    private final AccountClient accountClient;




    public AccountSteps(TestContext testContext) {

        this.testContext = new TestContext();
        this.accountClient = new AccountClient();

    }

    //CT01
    @Given("que um novo usuario e criado")
    public void queUmNovoUsuarioECriado() {
        CreateUserRequest request = new CreateUserRequest("Sergio" + System.currentTimeMillis(), "Teste@123");
        CreateUserResponse response = accountClient.createUser(request);
        testContext.getScenarioContext().setUserId(response.getUserId());
        testContext.getScenarioContext().setUsername(response.getUsername());
    }

    @Then("o usuario deve ser criado com sucesso")
    public void oUsuarioDeveSerCriadoComSucesso() {
        assertNotNull(testContext.getScenarioContext().getUserId());
        assertNotNull(testContext.getScenarioContext().getUsername());
    }

    //CT02
    @When("o usuario solicita um token de autenticacao")
    public void oUsuarioSolicitaUmTokenDeAutenticacao() {
        GenerateTokenRequest tokenRequest = new GenerateTokenRequest(testContext.getScenarioContext().getUsername(), "Teste@123");
        GenerateTokenResponse response = accountClient.generateToken(tokenRequest);
        testContext.getScenarioContext().setToken(response.getToken());
    }

    @Then("o token deve ser gerado com sucesso")
    public void oTokenDeveSerGeradoComSucesso() {
        assertNotNull(testContext.getScenarioContext().getToken());
    }

    //CT03
    @Given("que o usuario possui um token valido")
    public void queOUsuarioPossuiUmTokenValido() {
        CreateUserRequest createUserRequest = new CreateUserRequest("sergio" + System.currentTimeMillis(),"Teste@123");
        CreateUserResponse createUserResponse = accountClient.createUser(createUserRequest);
        testContext.getScenarioContext().setUserId(createUserResponse.getUserId());
        testContext.getScenarioContext().setUsername(createUserResponse.getUsername());
        GenerateTokenRequest tokenRequest = new GenerateTokenRequest(createUserRequest.getUserName(), createUserRequest.getPassword());
        GenerateTokenResponse tokenResponse = accountClient.generateToken(tokenRequest);
        testContext.getScenarioContext().setToken(tokenResponse.getToken());
    }

    @When("a validacao de autorizacao e realizada")
    public void aValidacaoDeAutorizacaoERealizada() {
        AuthorizedRequest request = new AuthorizedRequest(testContext.getScenarioContext().getUsername(), "Teste@123");
        boolean authorized = accountClient.isAuthorized(request);
        testContext.getScenarioContext().setAuthorized(authorized);
    }

    @Then("o usuario deve estar autorizado")
    public void oUsuarioDeveEstarAutorizado() {
        assertTrue(testContext.getScenarioContext().isAuthorized());
    }


}
