package com.sofka.qa.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CartPage {
    public static final Target CHECKOUT_BUTTON = Target.the("Botón Checkout en carrito")
            .locatedBy("//a[contains(@href,'route=checkout/checkout') and contains(@class,'btn-primary')]");
}
