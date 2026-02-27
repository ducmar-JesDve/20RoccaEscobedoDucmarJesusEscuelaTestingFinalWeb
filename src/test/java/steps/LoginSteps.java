package steps;

import net.serenitybdd.annotations.Step;
import org.junit.Assert;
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
    public void ingresarUsuarioDesdeConfig(String tipoUsuario) {
        String usuario = loginPage.obtenerUsuario(tipoUsuario);
        loginPage.ingresarUsuario(usuario);
    }

    @Step
    public void ingresarPasswordDesdeConfig() {
        loginPage.ingresarPassword(loginPage.obtenerPassword());
    }
    @Step
    public void ingresarUsuario(String usuario) {
        loginPage.ingresarUsuario(usuario);
    }
    @Step
    public void ingresarPassword(String usuario) {
        loginPage.ingresarPassword(usuario);
    }

    @Step
    public void ingresarWrongPasswordDesdeConfig() {
        loginPage.ingresarPassword(loginPage.obtenerWrongPassword());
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

    @Step
    public void validarMensajeError() {
        assert loginPage.mensajeErrorVisible();
    }

    @Step
    public void validarMensajeError(String mensajeEsperado){
        String mensajeActual = loginPage.obtenerMensajeError();
        Assert.assertEquals(mensajeEsperado, mensajeActual);
    }
    @Step
    public void ingresarPasswordDesdeConfig(String tipoPassword) {
        String password = loginPage.obtenerPassword(tipoPassword);
        loginPage.ingresarPassword(password);
    }
}
