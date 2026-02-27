package page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

public class CheckoutPage extends PageObject {
    @FindBy(id = "first-name")
    WebElementFacade inputFirstName;

    @FindBy(id = "last-name")
    WebElementFacade inputLastName;

    @FindBy(id = "postal-code")
    WebElementFacade inputPostalCode;

    @FindBy(id = "continue")
    WebElementFacade btnContinue;

    @FindBy(id = "finish")
    WebElementFacade btnFinish;

    @FindBy(className = "title")
    WebElementFacade titulo;

    @FindBy(className = "complete-header")
    WebElementFacade mensajeConfirmacion;

    @FindBy(css = "h3[data-test='error']")
    WebElementFacade mensajeError;

    public void ingresarFirstName(String nombre){
        inputFirstName.type(nombre);
    }

    public void ingresarLastName(String apellido){
        inputLastName.type(apellido);
    }

    public void ingresarPostalCode(String postal){
        inputPostalCode.type(postal);
    }

    public void clickContinue(){
        btnContinue.click();
    }

    public void clickFinish(){
        btnFinish.click();
    }

    public boolean resumenVisible(){
        return titulo.waitUntilVisible().getText().contains("Overview");
    }

    public String obtenerMensajeConfirmacion(){
        return mensajeConfirmacion.waitUntilVisible().getText();
    }

    public String obtenerMensajeError(){
        return mensajeError.waitUntilVisible().getText();
    }

    public void abrirStepTwoDirecto(){
        openUrl("https://www.saucedemo.com/checkout-step-two.html");
    }

    public void abrirCompleteDirecto(){
        openUrl("https://www.saucedemo.com/checkout-complete.html");
    }

    public boolean estoyEnCarrito(){
        return getDriver().getCurrentUrl().contains("cart.html");
    }

    public boolean estoyEnConfirmacion(){
        return getDriver().getCurrentUrl().contains("checkout-complete.html");
    }
}
