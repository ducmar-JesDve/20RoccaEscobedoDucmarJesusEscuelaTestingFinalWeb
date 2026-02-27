package page;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.model.util.EnvironmentVariables;
import net.serenitybdd.core.di.SerenityInfrastructure;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import org.openqa.selenium.Keys;

@DefaultUrl("page:webdriver.base.url")
public class LoginPage extends PageObject {
    EnvironmentVariables environmentVariables =
            SerenityInfrastructure.getEnvironmentVariables();

    @FindBy(id = "user-name")
    WebElementFacade inputUsername;

    @FindBy(id = "password")
    WebElementFacade inputPassword;

    @FindBy(id = "login-button")
    WebElementFacade btnLogin;

    @FindBy(css = "h3[data-test='error']")
    WebElementFacade mensajeError;

    public void abrirPagina() {
        open();
    }

    public void ingresarUsuario(String usuario) {
        inputUsername.sendKeys(usuario);
    }

    public void ingresarPassword(String password) {
        inputPassword.sendKeys(password);
    }

    public void clickLogin() {
        btnLogin.click();
    }

    public void presionarEnter() {
        inputPassword.sendKeys(Keys.ENTER);
    }

    // ====== MÉTODOS PARA LEER CREDENCIALES ======

    public String obtenerUsuario(String tipoUsuario) {
        return EnvironmentSpecificConfiguration
                .from(environmentVariables)
                .getProperty("login." + tipoUsuario);
    }

    public String obtenerPassword() {
        return EnvironmentSpecificConfiguration
                .from(environmentVariables)
                .getProperty("login.password");
    }

    public String obtenerWrongPassword() {
        return EnvironmentSpecificConfiguration
                .from(environmentVariables)
                .getProperty("login.wrong_password");
    }

    public boolean mensajeErrorVisible() {
        return mensajeError.waitUntilVisible().isDisplayed();
    }

    public String obtenerMensajeError(){
        return mensajeError.waitUntilVisible().getText();
    }
    public String obtenerPassword(String tipoPassword) {
        return EnvironmentSpecificConfiguration
                .from(environmentVariables)
                .getProperty("login." + tipoPassword);
    }
}
