package stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;
import steps.InventorySteps;

public class InventoryStepDefinitions {
    @Steps
    InventorySteps inventorySteps;

    @Entonces("visualizo la lista de productos")
    public void visualizoListaProductos() {
        inventorySteps.validarListaProductosVisible();
    }

    @Entonces("valido que existan {int} productos en el inventario")
    public void validoCantidadProductos(int cantidad) {
        inventorySteps.validarCantidadProductos(cantidad);
    }

    @Cuando("agrego el producto {string}")
    public void agregoProducto(String producto) {
        inventorySteps.agregarProducto(producto);
    }

    @Cuando("remuevo el producto {string}")
    public void remuevoProducto(String producto) {
        inventorySteps.removerProducto(producto);
    }

    @Entonces("valido que el carrito tenga {int} producto")
    public void validoCarrito(int cantidad) {
        inventorySteps.validarCantidadCarrito(cantidad);
    }

    @Entonces("valido que el carrito este vacio")
    public void validoCarritoVacio() {
        inventorySteps.validarCarritoVacio();
    }

    @Cuando("selecciono el filtro {string}")
    public void seleccionoFiltro(String filtro) {
        inventorySteps.seleccionarFiltro(filtro);
    }

    @Entonces("valido que los productos esten ordenados correctamente por {string}")
    public void validoOrdenamiento(String tipo) {
        inventorySteps.validarOrdenamiento(tipo);
    }

    @Entonces("valido que el boton Remove no exista para el producto {string}")
    public void validarRemoveNoExiste(String producto) {
        inventorySteps.validarBotonRemoveNoExiste(producto);
    }

    @Cuando("abro directamente la URL de inventory")
    public void abrirInventoryDirecto() {
        inventorySteps.abrirInventorySinLogin();
    }

    @Entonces("soy redirigido al login")
    public void redirigidoLogin() {
        inventorySteps.validarRedireccionLogin();
    }
    @Dado("que cierro la sesion")
    public void cerrarSesion() {
        inventorySteps.cerrarSesion();
    }

    @Y("hago clic en el carrito")
    public void hagoClicEnElCarrito() {
        inventorySteps.hacerClickEnCarrito();
    }

    @Y("hago clic en el boton Checkout")
    public void hagoClicEnElBotonCheckout() {
        inventorySteps.hacerClickEnCheckout();
    }

}
