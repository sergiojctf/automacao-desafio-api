Feature: Consulta de usuarios com livros reservados

  Scenario: Consultar usuario com livros reservados
    Given que o usuario possui livros reservados
    When os detalhes do usuario sao consultados
    Then os livros reservados devem ser exibidos no perfil