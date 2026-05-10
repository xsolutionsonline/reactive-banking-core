Feature: Procesamiento de Pagos en Tiempo Real
  Como cliente del banco
  Quiero realizar un pago instantáneo
  Para que el receptor reciba los fondos de inmediato

  Scenario: Pago exitoso con saldo suficiente
    Given que la cuenta "ACC-MASTER" tiene un saldo de 1000.00 USD
    When se solicita un pago por 200.00 USD para la cuenta "ACC-DESTINY"
    Then el estado del pago debe ser "ACCEPTED"
    And el nuevo saldo de "ACC-MASTER" debe ser 800.00 USD