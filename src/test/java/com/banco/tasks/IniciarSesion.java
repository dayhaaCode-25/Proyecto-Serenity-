package com.banco.tasks;

import com.banco.ui.PaginaAcceso;
import com.banco.util.Constantes;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IniciarSesion implements Task {

    private final String credencialUsuario;
    private final String clave;

    public IniciarSesion(String credencialUsuario, String clave) {
        this.credencialUsuario = credencialUsuario;
        this.clave = clave;
    }

    public static IniciarSesion iniciarSesion(String credencialUsuario, String clave) {
        return Tasks.instrumented(IniciarSesion.class, credencialUsuario, clave);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(Constantes.URL),
                WaitUntil.the(PaginaAcceso.CAMPO_NOMBRE_USUARIO, isVisible()).forNoMoreThan(60).seconds(),
                Enter.theValue(credencialUsuario).into(PaginaAcceso.CAMPO_NOMBRE_USUARIO),
                Enter.theValue(clave).into(PaginaAcceso.CAMPO_CONTRASENA),
                Click.on(PaginaAcceso.BOTON_ACCEDER)
        );
    }
}
