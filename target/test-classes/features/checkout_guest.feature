Feature: OpenCart - Compra como invitado

  Scenario: Comprar dos productos y finalizar como invitado
    Given que el usuario ingresa al portal OpenCart
    When agrega dos productos al carrito
    And visualiza el carrito
    And completa el checkout como invitado
    Then el sistema muestra el mensaje "Your order has been placed!"

