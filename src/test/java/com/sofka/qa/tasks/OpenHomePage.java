package com.sofka.qa.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class OpenHomePage {
    public static Task open() {
        return Task.where("{0} abre OpenCart",
                Open.url("http://opencart.abstracta.us/")
        );
    }
}
