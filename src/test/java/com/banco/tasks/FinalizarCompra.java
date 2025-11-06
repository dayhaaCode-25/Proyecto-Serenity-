package com.banco.tasks;

import com.banco.ui.PaginaResumenPedido;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FinalizarCompra implements Task {

    public FinalizarCompra() {
        // Constructor sin parámetros
    }

    public static FinalizarCompra finalizarLaCompra() {
        return Tasks.instrumented(FinalizarCompra.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(PaginaResumenPedido.BOTON_FINALIZAR_COMPRA, isVisible()).forNoMoreThan(30).seconds(),
                Click.on(PaginaResumenPedido.BOTON_FINALIZAR_COMPRA)
        );
    }
}
