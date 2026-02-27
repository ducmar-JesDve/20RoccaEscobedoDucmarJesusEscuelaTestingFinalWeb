package stepdefinitions;


import io.cucumber.java.PendingException;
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

    @Cuando("ingreso el usuario {string} desde configuracion")
    public void ingresoUsuarioDesdeConfig(String tipoUsuario) {
        if(tipoUsuario == null || tipoUsuario.isEmpty()) {
            loginSteps.ingresarUsuario("");   // mandar vacío
        } else {
            loginSteps.ingresarUsuarioDesdeConfig(tipoUsuario);
        }
    }

    @Y("ingreso la contraseña desde configuracion")
    public void ingresoPasswordConfig() {
        loginSteps.ingresarPasswordDesdeConfig();
    }
    @Y("escribo la contraseña {string}")
    public void ingresarPassword(String tipoPassword) {

        if(tipoPassword == null || tipoPassword.isEmpty()) {
            loginSteps.ingresarPassword("");
        } else {
            loginSteps.ingresarPasswordDesdeConfig(tipoPassword);
        }
    }

    @Y("ingreso la contraseña incorrecta desde configuracion")
    public void ingresoWrongPasswordConfig() {
        loginSteps.ingresarWrongPasswordDesdeConfig();
    }

    @Y("hago clic en el boton login")
    public void clickLogin() {
        loginSteps.hacerClickLogin();
    }

    @Y("presiono la tecla Enter")
    public void presionarEnter() {
        loginSteps.presionarEnter();
    }

    @Entonces("visualizo la pagina de inventario")
    public void validarInventario() {
        loginSteps.validarPaginaInventario();
    }

    @Entonces("visualizo el mensaje de error {string}")
    public void visualizoElMensajeDeError(String mensaje) {
        loginSteps.validarMensajeError(mensaje);
    }
    @Entonces("visualizo el mensaje de error")
    public void validarMensajeError() {
        loginSteps.validarMensajeError();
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
