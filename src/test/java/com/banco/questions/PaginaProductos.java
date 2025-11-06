package com.banco.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class PaginaProductos implements Question<String> {
    
    private static final Target TITULO_PAGINA_PRODUCTOS = Target.the("Título de la página de productos")
            .locatedBy("//span[@class='title']");
    
    public static PaginaProductos estaVisible() {
        return new PaginaProductos();
    }
    
    @Override
    public String answeredBy(Actor actor) {
        return Text.of(TITULO_PAGINA_PRODUCTOS).answeredBy(actor);
    }
}
