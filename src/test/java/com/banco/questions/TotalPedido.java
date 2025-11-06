package com.banco.questions;

import com.banco.ui.PaginaResumenPedido;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.math.BigDecimal;

public class TotalPedido implements Question<BigDecimal> {
    
    public static TotalPedido montoFinal() {
        return new TotalPedido();
    }
    
    @Override
    public BigDecimal answeredBy(Actor actor) {
        String totalTexto = Text.of(PaginaResumenPedido.ETIQUETA_TOTAL_FINAL).answeredBy(actor);
        // Extraer el valor numérico del texto (ej: "Total: $32.39" -> "32.39")
        String valorNumerico = totalTexto.replaceAll("[^\\d.]", "");
        return new BigDecimal(valorNumerico);
    }
}
