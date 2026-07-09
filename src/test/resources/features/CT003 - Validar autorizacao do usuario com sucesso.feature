Feature: Validação token de autorização

  Scenario: CT003 - Validar autorizacao do usuario com sucesso
    Given que o usuario possui um token valido
    When a validacao de autorizacao e realizada
    Then o usuario deve estar autorizado