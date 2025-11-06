package com.banco.tasks;

import com.banco.ui.PaginaCarrito;
import com.banco.ui.PaginaCheckoutInformacion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class Checkout implements Task {

    private final String nombreCliente;
    private final String apellidoCliente;
    private final String codigoPostal;

    public Checkout(String nombreCliente, String apellidoCliente, String codigoPostal) {
        this.nombreCliente = nombreCliente;
        this.apellidoCliente = apellidoCliente;
        this.codigoPostal = codigoPostal;
    }

    public static Checkout iniciarYCompletarDatos(String nombreCliente, String apellidoCliente, String codigoPostal) {
        return Tasks.instrumented(Checkout.class, nombreCliente, apellidoCliente, codigoPostal);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaCarrito.BOTON_CHECKOUT),
                Enter.theValue(nombreCliente).into(PaginaCheckoutInformacion.CAMPO_NOMBRE),
                Enter.theValue(apellidoCliente).into(PaginaCheckoutInformacion.CAMPO_APELLIDO),
                Enter.theValue(codigoPostal).into(PaginaCheckoutInformacion.CAMPO_CODIGO_POSTAL),
                Click.on(PaginaCheckoutInformacion.BOTON_CONTINUAR_FINALIZAR)
        );
    }
}
