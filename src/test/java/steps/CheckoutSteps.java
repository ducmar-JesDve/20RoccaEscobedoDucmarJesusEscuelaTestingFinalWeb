package steps;

import net.serenitybdd.annotations.Step;
import org.junit.Assert;
import page.CheckoutPage;
import page.InventoryPage;

public class CheckoutSteps {
    CheckoutPage checkoutPage;
    InventoryPage inventoryPage;

    @Step
    public void ingresarFirstName(String nombre){
        checkoutPage.ingresarFirstName(nombre);
    }

    @Step
    public void ingresarLastName(String apellido){
        checkoutPage.ingresarLastName(apellido);
    }

    @Step
    public void ingresarPostalCode(String postal){
        checkoutPage.ingresarPostalCode(postal);
    }

    @Step
    public void continuar(){
        checkoutPage.clickContinue();
    }

    @Step
    public void finalizar(){
        checkoutPage.clickFinish();
    }

    @Step
    public void validarResumen(){
        Assert.assertTrue(checkoutPage.resumenVisible());
    }

    @Step
    public void validarMensajeConfirmacion(String mensaje){
        Assert.assertEquals(mensaje, checkoutPage.obtenerMensajeConfirmacion());
    }

    @Step
    public void validarMensajeError(String mensaje){
        Assert.assertEquals(mensaje, checkoutPage.obtenerMensajeError());
    }

    @Step
    public void validarCarritoVacio(){
        Assert.assertEquals(0, inventoryPage.obtenerCantidadCarrito());
    }

    @Step
    public void abrirStepTwoDirecto(){
        checkoutPage.abrirStepTwoDirecto();
    }

    @Step
    public void abrirCompleteDirecto(){
        checkoutPage.abrirCompleteDirecto();
    }

    @Step
    public void validarRedireccionCarrito(){
        Assert.assertTrue(checkoutPage.estoyEnCarrito());
    }

    @Step
    public void validarRedireccionConfirmacion(){
        Assert.assertTrue(checkoutPage.estoyEnConfirmacion());
    }
}
