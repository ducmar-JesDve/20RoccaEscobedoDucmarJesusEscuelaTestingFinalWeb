package steps;

import net.serenitybdd.annotations.Step;
import org.junit.Assert;
import page.InventoryPage;

import java.util.Collections;
import java.util.List;

public class InventorySteps {
    InventoryPage inventoryPage;

    @Step
    public void validarListaProductosVisible() {
        Assert.assertTrue(inventoryPage.listaProductosVisible());
    }

    @Step
    public void validarCantidadProductos(int cantidadEsperada) {
        Assert.assertEquals(cantidadEsperada, inventoryPage.obtenerCantidadProductos());
    }

    @Step
    public void agregarProducto(String producto) {
        inventoryPage.agregarProducto(producto);
    }

    @Step
    public void removerProducto(String producto) {
        inventoryPage.removerProducto(producto);
    }

    @Step
    public void validarCantidadCarrito(int cantidadEsperada) {
        Assert.assertEquals(cantidadEsperada, inventoryPage.obtenerCantidadCarrito());
    }

    @Step
    public void validarCarritoVacio() {
        Assert.assertEquals(0, inventoryPage.obtenerCantidadCarrito());
    }

    @Step
    public void seleccionarFiltro(String filtro) {
        inventoryPage.seleccionarFiltro(filtro);
    }

    @Step
    public void validarOrdenamiento(String tipo) {

        if (tipo.equals("nombreAZ")) {
            List<String> lista = inventoryPage.obtenerNombresProductos();
            List<String> copia = lista.stream().sorted().toList();
            Assert.assertEquals(copia, lista);
        }

        if (tipo.equals("nombreZA")) {
            List<String> lista = inventoryPage.obtenerNombresProductos();
            List<String> copia = lista.stream().sorted(Collections.reverseOrder()).toList();
            Assert.assertEquals(copia, lista);
        }

        if (tipo.equals("precioASC")) {
            List<Double> lista = inventoryPage.obtenerPreciosProductos();
            List<Double> copia = lista.stream().sorted().toList();
            Assert.assertEquals(copia, lista);
        }

        if (tipo.equals("precioDESC")) {
            List<Double> lista = inventoryPage.obtenerPreciosProductos();
            List<Double> copia = lista.stream().sorted(Collections.reverseOrder()).toList();
            Assert.assertEquals(copia, lista);
        }
    }
    @Step
    public void validarBotonRemoveNoExiste(String producto) {
        Assert.assertFalse(inventoryPage.botonRemoveExiste(producto));
    }

    @Step
    public void abrirInventorySinLogin() {
        inventoryPage.abrirInventoryDirecto();
    }

    @Step
    public void validarRedireccionLogin() {
        Assert.assertTrue(inventoryPage.estoyEnLogin());
    }

    @Step
    public void cerrarSesion() {
        inventoryPage.cerrarSesion();
    }


    @Step("Hacer clic en el carrito")
    public void hacerClickEnCarrito() {
        inventoryPage.hacerClickEnCarrito();
    }

    @Step("Hacer clic en el botón Checkout")
    public void hacerClickEnCheckout() {
        inventoryPage.hacerClickEnCheckout();
    }
}
