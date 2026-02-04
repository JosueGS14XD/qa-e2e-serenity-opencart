package com.sofka.qa.tasks;

import com.sofka.qa.ui.OpenCartHomePage;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddTwoProductsToCart {

    public static Task now() {
        return Task.where("{0} agrega 2 productos al carrito",
                WaitUntil.the(OpenCartHomePage.addToCartButtonForProduct("MacBook"), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(OpenCartHomePage.addToCartButtonForProduct("MacBook")),
                Click.on(OpenCartHomePage.addToCartButtonForProduct("iPhone"))
        );
    }
}
