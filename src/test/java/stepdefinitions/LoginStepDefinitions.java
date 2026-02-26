package stepdefinitions;


import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;

import steps.LoginSteps;

public class LoginStepDefinitions {
    @Steps
    LoginSteps loginSteps;

    @Dado("que el usuario abre la página de SauceDemo")
    public void abrirPagina() {
        loginSteps.abrirPaginaSauceDemo();
    }

    @Cuando("escribo el usuario {string}")
    public void ingresarUsuario(String usuario) {
        loginSteps.ingresarUsuario(usuario);
    }

    @Y("escribo la contraseña {string}")
    public void ingresarPassword(String password) {
        loginSteps.ingresarPassword(password);
    }

    @Y("hago clic en el boton login")
    public void clickLogin() {
        loginSteps.hacerClickLogin();
    }

    @Y("presiono Enter")
    public void presionarEnter() {
        loginSteps.presionarEnter();
    }

    @Entonces("visualizo la pagina de inventario")
    public void validarInventario() {
        loginSteps.validarPaginaInventario();
    }

    @Y("visualizo el logo Swag Labs")
    public void validarLogo() {
        loginSteps.validarLogoVisible();
    }

    @Y("visualizo el boton Open Menu")
    public void validarBotonMenu() {
        loginSteps.validarBotonMenuVisible();
    }
}
