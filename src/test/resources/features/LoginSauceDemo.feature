# language: es

  Característica: Como QE quiero automatizar la pagina de SauceDemo correspondiente al login

  Antecedentes: Acceder a SauceDemo
    Dado que el usuario abre la página de SauceDemo

  @TEST-1 @HappyPath
  Escenario: Verificar el Logeo exitoso con el usuario estandar - OK
  Cuando escribo el usuario "standard_user"
  Y escribo la contraseña "secret_sauce"
  Y hago clic en el boton login
  Entonces visualizo la pagina de inventario
