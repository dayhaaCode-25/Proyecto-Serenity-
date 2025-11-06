package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaResumenPedido {

    public static final Target ETIQUETA_TOTAL_ITEMS = Target.the("Etiqueta total de items")
            .locatedBy("//div[@class='summary_subtotal_label']");

    public static final Target ETIQUETA_TOTAL_FINAL = Target.the("Etiqueta total final")
            .locatedBy("//div[@class='summary_total_label']");

    public static final Target BOTON_FINALIZAR_COMPRA = Target.the("Botón finalizar compra")
            .locatedBy("//button[@id='finish']");

}
