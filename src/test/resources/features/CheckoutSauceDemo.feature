# language: es
@Checkout
Característica: Como QE quiero automatizar la pagina de SauceDemo correspondiente al Checkout

  Antecedentes:
    Dado que el usuario abre la página de SauceDemo
    Cuando ingreso el usuario "standard_user" desde configuracion
    Y ingreso la contraseña desde configuracion
    Y hago clic en el boton login
    Entonces visualizo la pagina de inventario
    Cuando agrego el producto "Sauce Labs Backpack"
    Y hago clic en el carrito
    Y hago clic en el boton Checkout

  @TEST-1 @HappyPath @CompraExitosa
  Escenario: Verificar la finalizacion de una compra exitosamente en SauceDemo - OK
    Cuando ingreso First Name "Juan"
    Y ingreso Last Name "Perez"
    Y ingreso Postal Code "15001"
    Y hago clic en Continue
    Entonces visualizo el resumen de compra
    Cuando hago clic en Finish
    Entonces visualizo el mensaje "Thank you for your order!"
    Y valido que el carrito este vacio
    Y soy redirigido correctamente a la pagina de confirmacion

  @TEST-2 @UnhappyPath @ProvarValidaciones
  Esquema del escenario: Verificar campos obligatorios en Checkout y mostrar mensaje de error en SauceDemo - ERROR
    Cuando ingreso First Name "<nombre>"
    Y ingreso Last Name "<apellido>"
    Y ingreso Postal Code "<postal>"
    Y hago clic en Continue
    Entonces visualizo el mensaje de error "<mensaje>"

    Ejemplos:
      | nombre | apellido | postal | mensaje |
      |        | Perez    | 15001  | Error: First Name is required |
      | Juan   |          | 15001  | Error: Last Name is required |
      | Juan   | Perez    |        | Error: Postal Code is required |
      |        |          |        | Error: First Name is required |


  @TEST-3 @UnhappyPath @AccederDirectoACheckout-step-two
  Escenario: Intentar acceder a checkout-step-two sin estar logueado en SauceDemo - ERROR
    Dado que cierro la sesion
    Y abro directamente la URL de checkout-step-two
    Entonces soy redirigido al login

  @TEST-4 @UnhappyPath @AccederDirectoACheckout-complete
  Escenario: Intentar acceder a checkout-complete sin estar logueado en SauceDemo - ERROR
    Dado que cierro la sesion
    Y abro directamente la URL de checkout-complete
    Entonces soy redirigido al login


