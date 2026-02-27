package stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;
import steps.CheckoutSteps;

public class CheckoutStepDefinitions {
    @Steps
    CheckoutSteps checkoutSteps;

    @Cuando("ingreso First Name {string}")
    public void ingresoFirstName(String nombre){
        checkoutSteps.ingresarFirstName(nombre);
    }

    @Cuando("ingreso Last Name {string}")
    public void ingresoLastName(String apellido){
        checkoutSteps.ingresarLastName(apellido);
    }

    @Cuando("ingreso Postal Code {string}")
    public void ingresoPostalCode(String postal){
        checkoutSteps.ingresarPostalCode(postal);
    }

    @Cuando("hago clic en Continue")
    public void clickContinue(){
        checkoutSteps.continuar();
    }

    @Cuando("hago clic en Finish")
    public void clickFinish(){
        checkoutSteps.finalizar();
    }

    @Entonces("visualizo el resumen de compra")
    public void validarResumen(){
        checkoutSteps.validarResumen();
    }

    @Entonces("visualizo el mensaje {string}")
    public void validarMensaje(String mensaje){
        checkoutSteps.validarMensajeConfirmacion(mensaje);
    }

    /*@Entonces("visualizo el mensaje de error {string}")
    public void validarError(String mensaje){
        checkoutSteps.validarMensajeError(mensaje);
    }*/

    @Y("abro directamente la URL de checkout-step-two")
    public void abrirStepTwo(){
        checkoutSteps.abrirStepTwoDirecto();
    }

    @Y("abro directamente la URL de checkout-complete")
    public void abrirComplete(){
        checkoutSteps.abrirCompleteDirecto();
    }

    @Entonces("soy redirigido al carrito")
    public void redirigidoCarrito(){
        checkoutSteps.validarRedireccionCarrito();
    }

    @Entonces("soy redirigido correctamente a la pagina de confirmacion")
    public void redirigidoConfirmacion(){
        checkoutSteps.validarRedireccionConfirmacion();
    }
}
