package com.banco.tasks;

import com.banco.ui.PaginaCatalogoProductos;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class AgregarProducto implements Task {

    private final String nombreProducto;

    public AgregarProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public static AgregarProducto agregarProducto(String nombreProducto) {
        return Tasks.instrumented(AgregarProducto.class, nombreProducto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaCatalogoProductos.BOTON_AGREGAR_PRODUCTO.of(nombreProducto))
        );
    }
}
