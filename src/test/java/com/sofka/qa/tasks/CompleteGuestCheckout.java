package com.sofka.qa.tasks;

import com.sofka.qa.ui.CartPage;
import com.sofka.qa.ui.CheckoutPage;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;

import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompleteGuestCheckout {

    public static Task now() {
        String email = "qa_auto_" + System.currentTimeMillis() + "@mail.com";

        return Task.where("{0} completa checkout como invitado",
                WaitUntil.the(CartPage.CHECKOUT_BUTTON, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(CartPage.CHECKOUT_BUTTON),

                WaitUntil.the(CheckoutPage.GUEST_RADIO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.GUEST_RADIO),
                Click.on(CheckoutPage.CONTINUE_ACCOUNT),

                // Billing details
                WaitUntil.the(CheckoutPage.FIRSTNAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue("Juan").into(CheckoutPage.FIRSTNAME),
                Enter.theValue("Perez").into(CheckoutPage.LASTNAME),
                Enter.theValue(email).into(CheckoutPage.EMAIL),
                Enter.theValue("0999999999").into(CheckoutPage.TELEPHONE),
                Enter.theValue("Av. Siempre Viva 123").into(CheckoutPage.ADDRESS),
                Enter.theValue("Guayaquil").into(CheckoutPage.CITY),
                Enter.theValue("090101").into(CheckoutPage.POSTCODE),

                SelectFromOptions.byVisibleText("Ecuador").from(CheckoutPage.COUNTRY),
                // a veces ZONE carga con delay
                WaitUntil.the(CheckoutPage.ZONE, isVisible()).forNoMoreThan(10).seconds(),
                SelectFromOptions.byIndex(1).from(CheckoutPage.ZONE),

                Click.on(CheckoutPage.CONTINUE_GUEST),

                // Shipping method
                WaitUntil.the(CheckoutPage.CONTINUE_SHIPPING_METHOD, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.CONTINUE_SHIPPING_METHOD),

                // Payment method (aceptar términos)
                WaitUntil.the(CheckoutPage.TERMS_AGREE, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.TERMS_AGREE),
                Click.on(CheckoutPage.CONTINUE_PAYMENT_METHOD),

                // Confirm
                WaitUntil.the(CheckoutPage.CONFIRM_ORDER, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.CONFIRM_ORDER)
        );
    }
}
