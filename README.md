# Framework base de automatización web (Java + Selenium + Cucumber)

Este repositorio es un proyecto base de automatización de pruebas web en **Java**. Lo he montado replicando la estructura y la forma de trabajar del framework con el que he trabajado en proyectos reales (arquitectura por capas, BDD en español, Page Object Model y configuración externa en YAML), pero totalmente independiente y sin librerías privadas.

Para las pruebas de ejemplo estoy usando la web pública de [SauceDemo](https://www.saucedemo.com/).

## Tecnologías utilizadas

* **Java 17** y **Maven**
* **Selenium 4**
* **Cucumber 7** (Gherkin en español) + **JUnit 5**
* **Allure** para los reportes en HTML y capturas de pantalla
* **SnakeYAML** para leer la configuración desde `config.yaml`
* **Lombok**

## Estructura del proyecto

* `hooks/`: gestión del navegador (`DriverManager`), hooks de arranque/cierre (`ConfigurationHook`) y lectura de configuración (`ConfigHolder`).
* `poms/`: clases de cada pantalla (heredan de `BasePageObject`) y `WebActions` con las acciones reutilizables de Selenium y validaciones.
* `steps/`: definición de los pasos enlazados a los `.feature`.
* `tasks/` y `models/`: preparados para añadir tareas reutilizables y modelos de datos conforme crezcan los escenarios.
* `Runner.java`: clase lanzadora con los filtros de tags (`@Test01`, etc.).
* `src/test/resources/`: archivos `.feature`, `allure.properties` y `config.yaml`.

## Configuración

En `src/test/resources/config.yaml` se configuran los entornos (`INT`, `PRE`), el navegador por defecto (`ChromeLocal`, `FirefoxLocal`, `EdgeLocal`), los argumentos de lanzamiento y los timeouts.

## Cómo ejecutarlo

Se puede lanzar directamente desde `Runner.java` en el IDE o por consola con Maven:

```bash
mvn clean test