package com.sofka.qa.tasks;

import com.sofka.qa.ui.OpenCartHomePage;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ViewCart {

    public static Task now() {
        return Task.where("{0} visualiza el carrito",
                Click.on(OpenCartHomePage.CART_TOTAL_BUTTON),
                WaitUntil.the(OpenCartHomePage.VIEW_CART_LINK, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(OpenCartHomePage.VIEW_CART_LINK)
        );
    }
}
