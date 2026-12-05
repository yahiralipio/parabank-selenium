@pagos
Feature: Pago de servicios (Bill Pay)

  Scenario Outline: Pago exitoso a beneficiarios
    Given que Ana es un cliente registrado en el banco
    When paga el siguiente servicio:
      | beneficiario   | monto  |
      | <beneficiario> | <monto> |
    Then debería ver el título "Bill Payment Complete"
    And debería ver el mensaje de confirmación de pago "Bill Payment to <beneficiario> in the amount of $<montoFormateado>"

    Examples:
      | beneficiario | monto | montoFormateado |
      | Luz del Sur  | 120.50| 120.50          |
      | Sedapal      | 45    | 45.00           |

  Scenario: Cuentas que no coinciden
    Given que Ana es un cliente registrado en el banco
    When ingresa un número de cuenta de verificación distinto al Account #
    Then debería ver el mensaje de error de pago "The account numbers do not match."