package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaConfirmacion {

    public static final Target MENSAJE_CONFIRMACION_EXITOSA = Target.the("Mensaje de confirmación exitosa")
            .locatedBy("//h2[contains(text(),'Thank you for your order!')]");

    public static final Target BOTON_VOLVER_A_INICIO = Target.the("Botón volver a inicio")
            .locatedBy("//button[@id='back-to-products']");

}
