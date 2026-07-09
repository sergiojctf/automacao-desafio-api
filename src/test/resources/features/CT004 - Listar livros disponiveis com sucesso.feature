Feature: Listagem de livros disponíveis

  Scenario: Listar livros disponiveis com sucesso
    When os livros disponiveis sao consultados
    Then a lista de livros deve ser retornada com sucesso