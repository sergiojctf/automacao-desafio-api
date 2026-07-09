Feature: : Book Store API

  Scenario: : Criar um novo usuario com sucesso
    Given que um novo usuario e criado
    Then o usuario deve ser criado com sucesso


  Scenario: Gerar token de autenticacao com sucesso
    Given que um novo usuario e criado
    When o usuario solicita um token de autenticacao
    Then o token deve ser gerado com sucesso


  Scenario: Validar autorizacao do usuario com sucesso
    Given que o usuario possui um token valido
    When a validacao de autorizacao e realizada
    Then o usuario deve estar autorizado


  Scenario: Listar livros disponiveis com sucesso
    When os livros disponiveis sao consultados
    Then a lista de livros deve ser retornada com sucesso


  Scenario: Reservar dois livros com sucesso
    Given que o usuario esta autenticado
    When dois livros sao reservados para o usuario
    Then os livros devem ser adicionados ao perfil do usuario


  Scenario: Consultar usuario com livros reservados
    Given que o usuario possui livros reservados
    When os detalhes do usuario sao consultados
    Then os livros reservados devem ser exibidos no perfil