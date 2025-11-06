package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCheckoutInformacion {

    public static final Target CAMPO_NOMBRE = Target.the("Campo nombre")
            .locatedBy("//input[@id='first-name']");

    public static final Target CAMPO_APELLIDO = Target.the("Campo apellido")
            .locatedBy("//input[@id='last-name']");

    public static final Target CAMPO_CODIGO_POSTAL = Target.the("Campo código postal")
            .locatedBy("//input[@id='postal-code']");

    public static final Target BOTON_CONTINUAR_FINALIZAR = Target.the("Botón continuar/finalizar")
            .locatedBy("//button[@id='continue']");

}
