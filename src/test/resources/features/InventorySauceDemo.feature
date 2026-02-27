# language: es
@Inventory
Característica: Como QE quiero automatizar la pagina de SauceDemo correspondiente al Inventory

  Antecedentes:
    Dado que el usuario abre la página de SauceDemo
    Cuando ingreso el usuario "standard_user" desde configuracion
    Y ingreso la contraseña desde configuracion
    Y hago clic en el boton login
    Entonces visualizo la pagina de inventario

  @TEST-1 @HappyPath @VisualizacionProductos
  Escenario: Verificar que se visualicen los productos en SauceDemo - OK
    Entonces visualizo la lista de productos

  @TEST-2 @HappyPath @Visualizacion6Productos
  Escenario: Verificar que existan 6 productos en SauceDemo - OK
    Entonces valido que existan 6 productos en el inventario

  @TEST-3 @HappyPath @AgregarProductoCarrito
  Escenario: Agregar un producto al carrito en SauceDemo - OK
    Cuando agrego el producto "Sauce Labs Backpack"
    Entonces valido que el carrito tenga 1 producto

  @TEST-4 @HappyPath @QuitarProductoCarrito
  Escenario: Remover un producto del carrito en SauceDemo - OK
    Cuando agrego el producto "Sauce Labs Backpack"
    Y remuevo el producto "Sauce Labs Backpack"
    Entonces valido que el carrito este vacio

  @TEST-5 @HappyPath @AplicarFlitrosOrdenamiento
  Esquema del escenario: Validar ordenamiento de productos en SauceDemo - OK
    Cuando selecciono el filtro "<filtro>"
    Entonces valido que los productos esten ordenados correctamente por "<tipo>"

    Ejemplos:
      | filtro               | tipo       |
      | Name (A to Z)        | nombreAZ   |
      | Name (Z to A)        | nombreZA   |
      | Price (low to high)  | precioASC  |
      | Price (high to low)  | precioDESC |

  @TEST-6 @UnhappyPath @RemoverProductoNoAgregado
  Escenario: Verificar que no se pueda remover un producto no agregado en SauceDemo - ERROR
    Entonces valido que el carrito este vacio
    Y valido que el boton Remove no exista para el producto "Sauce Labs Backpack"

  @TEST-7 @UnhappyPath @AccederDirectoAInventory
  Escenario: Verificar que no se pueda acceder a inventory sin haber realizado el login en SauceDemo - ERROR
    Dado que cierro la sesion
    Cuando abro directamente la URL de inventory
    Entonces soy redirigido al login

  @TEST-8 @UnhappyPath @NoDuplicidadProductos
  Esquema del escenario: Verificar que el carrito no duplique productos al agregar diferentes items en SauceDemo - ERROR
    Cuando agrego el producto "<producto1>"
    Y agrego el producto "<producto2>"
    Entonces valido que el carrito tenga 2 producto

    Ejemplos:
      | producto1              | producto2              |
      | Sauce Labs Backpack    | Sauce Labs Bike Light  |