package page;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.Keys;


public class LoginPage extends PageObject {
    @FindBy(id = "user-name")
    WebElementFacade inputUsername;

    @FindBy(id = "password")
    WebElementFacade inputPassword;

    @FindBy(id = "login-button")
    WebElementFacade btnLogin;

    public void abrirPagina() {
        openUrl("https://www.saucedemo.com/");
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
}
