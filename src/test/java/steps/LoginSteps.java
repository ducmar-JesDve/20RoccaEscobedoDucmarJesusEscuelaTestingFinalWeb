package steps;

import net.serenitybdd.annotations.Step;
import page.InventoryPage;
import page.LoginPage;

public class LoginSteps {
    LoginPage loginPage;
    InventoryPage inventoryPage;

    @Step
    public void abrirPaginaSauceDemo() {
        loginPage.abrirPagina();
    }

    @Step
    public void ingresarUsuario(String usuario) {
        loginPage.ingresarUsuario(usuario);
    }

    @Step
    public void ingresarPassword(String password) {
        loginPage.ingresarPassword(password);
    }

    @Step
    public void hacerClickLogin() {
        loginPage.clickLogin();
    }

    @Step
    public void presionarEnter() {
        loginPage.presionarEnter();
    }

    @Step
    public void validarPaginaInventario() {
        assert inventoryPage.paginaInventarioVisible();
    }

    @Step
    public void validarLogoVisible() {
        assert inventoryPage.logoVisible();
    }

    @Step
    public void validarBotonMenuVisible() {
        assert inventoryPage.botonMenuVisible();
    }
}
