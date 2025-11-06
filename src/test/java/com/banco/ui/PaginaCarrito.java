package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCarrito {

    public static final Target BOTON_REMOVE_PRODUCTO = Target.the("Botón remover producto {0}")
            .locatedBy("//div[@class='cart_item'][.//div[@class='inventory_item_name' and contains(text(),'{0}')]]//button[contains(@id,'remove')]");

    public static final Target BOTON_CHECKOUT = Target.the("Botón checkout")
            .locatedBy("//button[@id='checkout']");

}
