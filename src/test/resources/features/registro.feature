@registro
Feature: Registro de nuevos clientes en ParaBank

  @smoke @regresion
  Scenario: Registro exitoso con datos válidos
    Given que Ana está en la página de registro
    When completa el formulario de registro con los siguientes datos:
      | campo           | valor                            |
      | firstName       | Juan                             |
      | lastName        | Perez                            |
      | address         | Calle Falsa 123                  |
      | city            | Lima                             |
      | state           | Lima                             |
      | zipCode         | 15001                            |
      | phone           | 999888777                        |
      | ssn             | 123-45-6789                      |
      | username        | DatosDePrueba.usuarioAleatorio() |
      | password        | Pass1234!                        |
      | confirmPassword | Pass1234!                        |
    Then debería ver el mensaje de bienvenida y el mensaje "Your account was created successfully. You are now logged in."

  @validaciones
  Scenario Outline: Validaciones del formulario
    Given que Ana está en la página de registro
    When completa el formulario de registro con los siguientes datos:
      | campo           | valor             |
      | firstName       | <firstName>       |
      | lastName        | Perez             |
      | address         | Calle Falsa 123   |
      | city            | Lima              |
      | state           | Lima              |
      | zipCode         | 15001             |
      | phone           | 999888777         |
      | ssn             | <ssn>             |
      | username        | usuario_prueba    |
      | password        | Pass1234!         |
      | confirmPassword | <confirmPassword> |
    Then debería ver el mensaje de error "<mensajeError>"

    Examples:
      | firstName | ssn         | confirmPassword | mensajeError                        |
      |           | 123-45-6789 | Pass1234!       | First name is required.             |
      | Juan      |             | Pass1234!       | Social Security Number is required. |
      | Juan      | 123-45-6789 | Pass5678!       | Passwords did not match.            |