Feature: Geração de token de autenticação de usuário

  Scenario: CT002 - Gerar token de autenticacao com sucesso
    Given que um novo usuario e criado
    When o usuario solicita um token de autenticacao
    Then o token deve ser gerado com sucesso