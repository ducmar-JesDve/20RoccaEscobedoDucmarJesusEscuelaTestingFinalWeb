Proyecto de Pruebas Automatizadas Web con Serenity

Este proyecto contiene un conjunto de pruebas automatizadas la Pagina [SauceDemo](https://www.saucedemo.com/), desarrolladas utilizando el framework Serenity. Las pruebas cubren varios modulos, incluyendo el login, Inventario y compras.

## 1. Prerrequisitos

Antes de ejecutar las pruebas, asegúrate de tener instalado y configurado lo siguiente en tu sistema:

*   **Java 17:** El proyecto está configurado para usar Java 17.
*   **Apache Maven:** Se utiliza para la gestión de dependencias y la ejecución de las pruebas.
*   **Variables de Entorno:**
    *   `JAVA_HOME`: Debe apuntar al directorio de instalación de tu JDK 17.
    *   `M2_HOME`: Debe apuntar al directorio de instalación de Maven.
    *   Asegúrate de que las carpetas `bin` de Java y Maven estén incluidas en la variable `Path` de tu sistema operativo.


## 2. Features desarrollados
*   **Login:** Automatizar pruebas para el módulo de Login en SauceDemo.

*   **Inventory:** Automatizar pruebas para el módulo de Inventario en SauceDemo.
    
*   **Checkout:** Automatizar pruebas para el módulo de Compra en SauceDemo.

## 3. Ejecución de las Pruebas

Todas las pruebas se ejecutan desde la línea de comandos, ubicándote en la raíz del proyecto. El proyecto permite ejecutar las pruebas según el Feature (Login, Inventory y Checkout), ID de prueba específico o por tipo de flujo (Happy Path o Unhappy Path).

## Feature Loign

Para ejecutar el conjunto completo de pruebas del feature Login, utiliza el siguiente comando. Ejecutar regresión completa en el entorno (`dev`).

```bash
mvn clean verify -Dcucumber.filter.tags="@Login" -Dit.test=LoginTest -Denvironment=dev
```
### Ejecutar por test específico

Para ejecutar un test específico del feature Login, utiliza el siguiente comando, indicando el test que se desea ejecutar en -Dcucumber.filter.tags="@".

```bash
mvn clean verify -Dit.test=LoginTest -Denvironment=dev -Dcucumber.filter.tags="@TEST-1"
```

### Ejecutar por tipo de flujo

Para ejecutar por tipo de flujo, utiliza los siguientes comandos, dependiendo del tipo de flujo deseado.

```bash
# Happy Paths
mvn clean verify -Dit.test=LoginTest -Denvironment=dev -Dcucumber.filter.tags="@HappyPath"

# Unhappy Paths
mvn clean verify -Dit.test=LoginTest -Denvironment=dev -Dcucumber.filter.tags="@UnhappyPath"
```

## Feature Inventory

Para ejecutar el conjunto completo de pruebas del feature Inventory, utiliza el siguiente comando. Ejecutar regresión completa en el entorno (`dev`).

```bash
mvn clean verify -Dcucumber.filter.tags="@Inventory" -Dit.test=InventoryTest -Denvironment=dev
```
### Ejecutar por test específico

Para ejecutar un test específico del feature Inventory, utiliza el siguiente comando, indicando el test que se desea ejecutar en -Dcucumber.filter.tags="@".

```bash
mvn clean verify -Dit.test=InventoryTest -Denvironment=dev -Dcucumber.filter.tags="@TEST-1"
```

### Ejecutar por tipo de flujo

Para ejecutar por tipo de flujo, utiliza los siguientes comandos, dependiendo del tipo de flujo deseado.

```bash
# Happy Paths
mvn clean verify -Dit.test=InventoryTest -Denvironment=dev -Dcucumber.filter.tags="@HappyPath"

# Unhappy Paths
mvn clean verify -Dit.test=InventoryTest -Denvironment=dev -Dcucumber.filter.tags="@UnhappyPath"
```


## Feature Checkout

Para ejecutar el conjunto completo de pruebas del feature Checkout, utiliza el siguiente comando. Ejecutar regresión completa en el entorno (`dev`).

```bash
mvn clean verify -Dcucumber.filter.tags="@Checkout" -Dit.test=CheckoutTest -Denvironment=dev
```
### Ejecutar por test específico

Para ejecutar un test específico del feature Inventory, utiliza el siguiente comando, indicando el test que se desea ejecutar en -Dcucumber.filter.tags="@".

```bash
mvn clean verify -Dit.test=CheckoutTest -Denvironment=dev -Dcucumber.filter.tags="@TEST-1"
```

### Ejecutar por tipo de flujo

Para ejecutar por tipo de flujo, utiliza los siguientes comandos, dependiendo del tipo de flujo deseado.

```bash
# Happy Paths
mvn clean verify -Dit.test=CheckoutTest -Denvironment=dev -Dcucumber.filter.tags="@HappyPath"

# Unhappy Paths
mvn clean verify -Dit.test=CheckoutTest -Denvironment=dev -Dcucumber.filter.tags="@UnhappyPath"
```
## 4. Visualización de Reportes en SERENITY REPORTS

Al ejecutar el siguiente comando, las pruebas se correrán y, al finalizar, se abrirá automáticamente el reporte interactivo generado localmente por Serenity BDD:

```bash
# 
mvn clean verify -Dit.test=LoginTest -Denvironment=dev -Dtags="@TEST-1" && start target/site/serenity/index.html

```