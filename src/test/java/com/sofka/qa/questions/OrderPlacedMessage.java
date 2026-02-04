package com.sofka.qa.questions;

import com.sofka.qa.ui.SuccessPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class OrderPlacedMessage {
    public static Question<String> text() {
        return actor -> Text.of(SuccessPage.SUCCESS_TITLE).answeredBy(actor);
    }
}
