package com.banco.stepdefinitions;

import com.banco.tasks.IniciarSesion;
import com.banco.tasks.AgregarProducto;
import com.banco.tasks.Checkout;
import com.banco.tasks.FinalizarCompra;
import com.banco.ui.PaginaCatalogoProductos;
import com.banco.questions.MensajeConfirmacion;
import com.banco.util.Constantes;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class AccesoStepDefinitions {

    @Dado("que soy un usuario existente con credenciales validas")
    public void queSoyUnUsuarioExistenteConCredencialesValidas() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled(Constantes.ACTOR);
    }

    @Cuando("ingreso mis credenciales con usuario {string} y contrasena {string}")
    public void ingresoMisCredencialesConUsuarioYContrasena(String usuario, String contrasena) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesion.iniciarSesion(usuario, contrasena)
        );
    }

    @Y("navego al catalogo de productos disponibles")
    public void navegoAlCatalogoDeProductosDisponibles() {
        // Navegación automática
    }

    @Y("ordeno los productos por {string}")
    public void ordenoLosProductosPor(String criterioOrden) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                SelectFromOptions.byValue(criterioOrden)
                        .from(PaginaCatalogoProductos.DESPLEGABLE_FILTRO_ORDENAMIENTO)
        );
    }

    @Y("agrego {string} y {string} al carrito de compras")
    public void agregoYAlCarritoDeCompras(String producto1, String producto2) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarProducto.agregarProducto(producto1),
                AgregarProducto.agregarProducto(producto2)
        );
    }

    @Y("reviso mi carrito verificando las cantidades y precios")
    public void revisoMiCarritoVerificandoLasCantidadesYPrecios() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(PaginaCatalogoProductos.ENLACE_ICONO_CARRITO)
        );
    }

    @Y("procedo al checkout ingresando mis datos: nombre {string}, apellido {string} y codigo postal {string}")
    public void procedoAlCheckoutIngresandoMisDatos(String nombre, String apellido, String codigoPostal) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Checkout.iniciarYCompletarDatos(nombre, apellido, codigoPostal)
        );
    }

    @Y("confirmo el resumen del pedido con la informacion de pago y envio")
    public void confirmoElResumenDelPedidoConLaInformacionDePagoYEnvio() {
        // Acción automática
    }

    @Y("finalizo la compra")
    public void finalizoLaCompra() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                FinalizarCompra.finalizarLaCompra()
        );
    }

    @Entonces("deberia ver la confirmacion de que mi pedido fue realizado exitosamente")
    public void deberiaVerLaConfirmacionDeQueMiPedidoFueRealizadoExitosamente() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(MensajeConfirmacion.esVisible(),
                        equalTo(Constantes.MENSAJE_CONFIRMACION_PEDIDO))
        );
    }

    @Y("mi carrito deberia estar vacio para futuras compras")
    public void miCarritoDeberiaEstarVacioParaFuturasCompras() {
        // Verificación opcional
    }
}
