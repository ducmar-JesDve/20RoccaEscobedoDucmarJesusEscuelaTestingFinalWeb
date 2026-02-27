package page;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends PageObject {
    @FindBy(className = "title")
    WebElementFacade titulo;

    @FindBy(className = "app_logo")
    WebElementFacade logo;

    @FindBy(id = "react-burger-menu-btn")
    WebElementFacade btnMenu;

    @FindBy(className = "inventory_item")
    List<WebElementFacade> listaProductos;

    @FindBy(className = "shopping_cart_badge")
    WebElementFacade badgeCarrito;

    @FindBy(className = "product_sort_container")
    WebElementFacade comboFiltro;

    @FindBy(id = "logout_sidebar_link")
    WebElementFacade btnLogout;

    @FindBy(id = "shopping_cart_container")
    WebElementFacade carritoIcono;

    @FindBy(id = "checkout")
    WebElementFacade botonCheckout;


    public boolean paginaInventarioVisible() {
        return titulo.isDisplayed();
    }

    public boolean logoVisible() {
        return logo.isDisplayed();
    }

    public boolean botonMenuVisible() {
        return btnMenu.isDisplayed();
    }


    public boolean listaProductosVisible() {
        return !listaProductos.isEmpty();
    }

    public int obtenerCantidadProductos() {
        return listaProductos.size();
    }

    public void agregarProducto(String nombreProducto) {
        $("//div[text()='" + nombreProducto + "']/ancestor::div[@class='inventory_item']//button").click();
    }

    public void removerProducto(String nombreProducto) {
        $("//div[text()='" + nombreProducto + "']/ancestor::div[@class='inventory_item']//button").click();
    }

    public int obtenerCantidadCarrito() {
        if (badgeCarrito.isPresent()) {
            return Integer.parseInt(badgeCarrito.getText());
        }
        return 0;
    }

    public void seleccionarFiltro(String filtro) {
        Select select = new Select(comboFiltro);
        select.selectByVisibleText(filtro);
    }

    public List<String> obtenerNombresProductos() {
        return $$(".inventory_item_name")
                .stream()
                .map(WebElementFacade::getText)
                .collect(Collectors.toList());
    }

    public List<Double> obtenerPreciosProductos() {
        return $$(".inventory_item_price")
                .stream()
                .map(e -> Double.parseDouble(e.getText().replace("$","")))
                .collect(Collectors.toList());
    }
    public boolean botonRemoveExiste(String nombreProducto) {
        return $("//div[text()='" + nombreProducto + "']/ancestor::div[@class='inventory_item']//button[text()='Remove']")
                .isPresent();
    }

    public void abrirInventoryDirecto() {
        openUrl("https://www.saucedemo.com/inventory.html");
    }

    public boolean estoyEnLogin() {
        return getDriver().getCurrentUrl().contains("saucedemo.com/");
    }

    public void cerrarSesion() {
        btnMenu.waitUntilClickable().click();
        btnLogout.waitUntilClickable().click();
    }

    public void hacerClickEnCarrito() {
        carritoIcono.click();
    }

    public void hacerClickEnCheckout() {
        botonCheckout.click();
    }
}
