package com.sofka.qa.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutPage {

    public static final Target GUEST_RADIO = Target.the("Opción Guest Checkout")
            .locatedBy("//input[@name='account' and @value='guest']");

    public static final Target CONTINUE_ACCOUNT = Target.the("Continue account")
            .locatedBy("//input[@id='button-account']");

    public static final Target FIRSTNAME = Target.the("Firstname")
            .locatedBy("//input[@id='input-payment-firstname']");

    public static final Target LASTNAME = Target.the("Lastname")
            .locatedBy("//input[@id='input-payment-lastname']");

    public static final Target EMAIL = Target.the("Email")
            .locatedBy("//input[@id='input-payment-email']");

    public static final Target TELEPHONE = Target.the("Telephone")
            .locatedBy("//input[@id='input-payment-telephone']");

    public static final Target ADDRESS = Target.the("Address 1")
            .locatedBy("//input[@id='input-payment-address-1']");

    public static final Target CITY = Target.the("City")
            .locatedBy("//input[@id='input-payment-city']");

    public static final Target POSTCODE = Target.the("Post Code")
            .locatedBy("//input[@id='input-payment-postcode']");

    public static final Target COUNTRY = Target.the("Country")
            .locatedBy("//select[@id='input-payment-country']");

    public static final Target ZONE = Target.the("Region/State")
            .locatedBy("//select[@id='input-payment-zone']");

    public static final Target CONTINUE_GUEST = Target.the("Continue guest billing")
            .locatedBy("//input[@id='button-guest']");

    public static final Target CONTINUE_SHIPPING_METHOD = Target.the("Continue shipping method")
            .locatedBy("//input[@id='button-shipping-method']");

    public static final Target TERMS_AGREE = Target.the("Checkbox agree terms")
            .locatedBy("//input[@name='agree']");

    public static final Target CONTINUE_PAYMENT_METHOD = Target.the("Continue payment method")
            .locatedBy("//input[@id='button-payment-method']");

    public static final Target CONFIRM_ORDER = Target.the("Confirm order")
            .locatedBy("//input[@id='button-confirm']");
}
