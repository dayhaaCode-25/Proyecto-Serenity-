package com.banco.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCatalogoProductos {

    public static final Target ENLACE_ICONO_CARRITO = Target.the("Enlace del icono del carrito")
            .locatedBy("//a[@class='shopping_cart_link']");

    public static final Target BOTON_AGREGAR_PRODUCTO = Target.the("Botón agregar producto {0}")
            .locatedBy("//div[@class='inventory_item'][.//div[@class='inventory_item_name' and contains(text(),'{0}')]]//button[contains(@id,'add-to-cart')]");

    public static final Target DESPLEGABLE_FILTRO_ORDENAMIENTO = Target.the("Desplegable filtro de ordenamiento")
            .locatedBy("//select[@data-test='product_sort_container']");

}
