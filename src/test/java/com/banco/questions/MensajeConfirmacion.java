package com.banco.questions;

import com.banco.ui.PaginaConfirmacion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class MensajeConfirmacion implements Question<String> {
    
    public static MensajeConfirmacion esVisible() {
        return new MensajeConfirmacion();
    }
    
    @Override
    public String answeredBy(Actor actor) {
        return Text.of(PaginaConfirmacion.MENSAJE_CONFIRMACION_EXITOSA).answeredBy(actor);
    }
}
