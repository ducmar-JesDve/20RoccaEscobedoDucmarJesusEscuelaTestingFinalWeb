# language: es
@Login
Característica: Como QE quiero automatizar la pagina de SauceDemo correspondiente al Login

  Antecedentes: Acceder a SauceDemo
    Dado que el usuario abre la página de SauceDemo

  @TEST-1 @HappyPath @IniciarSesion
  Escenario: Verificar el Logeo exitoso con el usuario standar_user en SauceDemo - OK
    Cuando ingreso el usuario "standard_user" desde configuracion
    Y ingreso la contraseña desde configuracion
    Y hago clic en el boton login
    Entonces visualizo la pagina de inventario

  @TEST-2 @HappyPath @IniciarSesionTodosLosUsuarios
  Esquema del escenario: Verificar el logeo exitoso de todos los usuarios activos en SauceDemo - OK
    Cuando ingreso el usuario "<usuario>" desde configuracion
    Y ingreso la contraseña desde configuracion
    Y hago clic en el boton login
    Entonces visualizo la pagina de inventario

    Ejemplos:
      |usuario|
      |standard_user|
      |problem_user   |
      |performance_user|
      |error_user             |
      |visual_user            |

  @TEST-3 @HappyPath @IniciarSesionPresionandoEnter
  Escenario: Verificar el logeo exitoso presionando Enter con usuario y contraseña correctos en SauceDemo - OK
    Cuando ingreso el usuario "standard_user" desde configuracion
    Y ingreso la contraseña desde configuracion
    Y presiono la tecla Enter
    Entonces visualizo la pagina de inventario

  @TEST-4 @HappyPath @VisualizarLogoYMenu
  Escenario: Verificar los elementos visibles luego del login en SauceDemo - OK
    Cuando ingreso el usuario "standard_user" desde configuracion
    Y ingreso la contraseña desde configuracion
    Y hago clic en el boton login
    Entonces visualizo la pagina de inventario
    Y visualizo el logo Swag Labs
    Y visualizo el boton Open Menu

  @TEST-5 @UnhappyPath @MensajeParaUsuarioIncorrecto
  Escenario: Verificar que se muestre el mensaje de error cuando el usuario es incorrecto en SauceDemo - ERROR
    Cuando ingreso el usuario "user_fals" desde configuracion
    Y ingreso la contraseña desde configuracion
    Y hago clic en el boton login
    Entonces visualizo el mensaje de error


  @TEST-6 @UnhappyPath @ValidacionLogin
  Esquema del escenario: Verificar la validacion del login con combinaciones incorrectas en SauceDemo - ERROR
    Cuando ingreso el usuario "<usuario>" desde configuracion
    Y escribo la contraseña "<password>"
    Y hago clic en el boton login
    Entonces visualizo el mensaje de error "<mensaje>"

    Ejemplos:
      | usuario          | password         | mensaje |
      | user_fals    | password         | Epic sadface: Username and password do not match any user in this service |
      | standard_user    | wrong_password   | Epic sadface: Username and password do not match any user in this service |
      |                  | password         | Epic sadface: Username is required |
      | standard_user    |                  | Epic sadface: Password is required |
      |                  |                  | Epic sadface: Username is required |

  @TEST-7 @UnhappyPath @MensajeParaUsuarioBloqueado
  Escenario: Verificar que un usuario bloqueado no pueda acceder a SauceDemo - ERROR
    Cuando ingreso el usuario "locked_user" desde configuracion
    Y ingreso la contraseña desde configuracion
    Y hago clic en el boton login
    Entonces visualizo el mensaje de error "Epic sadface: Sorry, this user has been locked out."



