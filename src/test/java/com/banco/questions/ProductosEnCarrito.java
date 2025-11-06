package com.banco.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class ProductosEnCarrito implements Question<String> {
    
    private static final Target CONTADOR_CARRITO = Target.the("Contador de productos en el carrito")
            .locatedBy("//span[@class='shopping_cart_badge']");
    
    public static ProductosEnCarrito cantidad() {
        return new ProductosEnCarrito();
    }
    
    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CONTADOR_CARRITO).answeredBy(actor);
    }
}
