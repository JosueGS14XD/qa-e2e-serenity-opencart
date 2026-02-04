package com.sofka.qa.ui;

import net.serenitybdd.screenplay.targets.Target;

public class OpenCartHomePage {

    public static Target addToCartButtonForProduct(String productName) {
        return Target.the("Botón Add to Cart de " + productName)
                .locatedBy("//div[contains(@class,'product-thumb') and .//a[normalize-space()='{0}']]//button[contains(@onclick,'cart.add')]")
                .of(productName);
    }

    public static final Target CART_TOTAL_BUTTON = Target.the("Botón del carrito superior")
            .locatedBy("//button[@type='button' and contains(@class,'btn-inverse') and .//span[@id='cart-total']]");

    public static final Target VIEW_CART_LINK = Target.the("Link View Cart del dropdown")
            .locatedBy("//ul[contains(@class,'dropdown-menu')]//a[contains(@href,'route=checkout/cart')]");
}
