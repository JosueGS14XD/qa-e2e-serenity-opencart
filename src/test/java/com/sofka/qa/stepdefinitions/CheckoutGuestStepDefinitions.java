package com.sofka.qa.stepdefinitions;

import com.sofka.qa.tasks.AddTwoProductsToCart;
import com.sofka.qa.tasks.CompleteGuestCheckout;
import com.sofka.qa.tasks.OpenHomePage;
import com.sofka.qa.tasks.ViewCart;
import com.sofka.qa.questions.OrderPlacedMessage;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class CheckoutGuestStepDefinitions {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("que el usuario ingresa al portal OpenCart")
    public void queElUsuarioIngresaAlPortalOpenCart() {
        OnStage.theActorCalled("cliente").attemptsTo(OpenHomePage.open());
    }

    @When("agrega dos productos al carrito")
    public void agregaDosProductosAlCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(AddTwoProductsToCart.now());
    }

    @And("visualiza el carrito")
    public void visualizaElCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(ViewCart.now());
    }

    @And("completa el checkout como invitado")
    public void completaElCheckoutComoInvitado() {
        OnStage.theActorInTheSpotlight().attemptsTo(CompleteGuestCheckout.now());
    }

    @Then("el sistema muestra el mensaje {string}")
    public void elSistemaMuestraElMensaje(String expected) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(OrderPlacedMessage.text(), containsString(expected))
        );
    }
}
