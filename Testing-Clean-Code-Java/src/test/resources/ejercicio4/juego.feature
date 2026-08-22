Feature: Juego de piedra, papel o tijera

  Scenario: Rock le gana a scissors
    Given el usuario elige "rock"
    And la computadora elige "scissors"
    When ellos juegan
    Then el usuario gana

  Scenario: Rock pierde contra paper
    Given el usuario elige "rock"
    And la computadora elige "paper"
    When ellos juegan
    Then el usuario pierde

  Scenario: Las mismas opciones producen empate
    Given el usuario elige "rock"
    And la computadora elige "rock"
    When ellos juegan
    Then el usuario empata
