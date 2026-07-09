Feature: Reserva de livros

  Scenario: Reservar dois livros com sucesso
    Given que o usuario esta autenticado
    When dois livros sao reservados para o usuario
    Then os livros devem ser adicionados ao perfil do usuario