package com.sofka.qa.ui;

import net.serenitybdd.screenplay.targets.Target;

public class SuccessPage {
    public static final Target SUCCESS_TITLE = Target.the("Título de orden exitosa")
            .locatedBy("//div[@id='content']//h1");
}
