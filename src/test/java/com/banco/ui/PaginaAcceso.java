package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaAcceso {

    public static final Target CAMPO_NOMBRE_USUARIO = Target.the("Campo nombre de usuario")
            .locatedBy("#user-name");

    public static final Target CAMPO_CONTRASENA = Target.the("Campo contraseña")
            .locatedBy("#password");

    public static final Target BOTON_ACCEDER = Target.the("Botón de acceder")
            .locatedBy("#login-button");

}

