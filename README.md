# Framework base de automatización web (Java + Selenium + Cucumber)

Este repositorio es un proyecto base de automatización de pruebas web en **Java**. Lo he montado replicando la estructura y la forma de trabajar del framework con el que he trabajado en proyectos reales (arquitectura por capas, BDD en español, Page Object Model y configuración externa en YAML), pero totalmente independiente y sin librerías privadas.

Para las pruebas de ejemplo estoy usando la web pública de [SauceDemo](https://www.saucedemo.com/).

## Tecnologías utilizadas

- **Java 17+** y **Maven**
- **Selenium 4**
- **Cucumber 7** (Gherkin en español) + **JUnit 5**
- **Allure** para los reportes en HTML y capturas de pantalla
- **SnakeYAML** para leer la configuración desde `config.yaml`
- **Lombok** y **SLF4J**

## Estructura del proyecto

- `hooks/`: gestión del navegador (`DriverManager`), hooks de arranque/cierre (`ConfigurationHook`) y lectura de configuración (`ConfigHolder`).
- `poms/`: clases de cada pantalla (`POMLogin`, `POMInventory`, que heredan de `BasePageObject`) y `WebActions` con las acciones reutilizables de Selenium y validaciones.
- `steps/`: definición de los pasos enlazados a los `.feature` (`DemoSteps`).
- `models/`: modelos de datos para los escenarios (`UserModel`).
- `tasks/`: preparado para añadir tareas reutilizables conforme crezcan los escenarios.
- `Runner.java`: clase lanzadora con los filtros de tags (`@Demo`, `@Test01`, `@Test02`, `@Test03`).
- `src/test/resources/`: archivos `.feature`, `allure.properties` y `config.yaml`.

## Escenarios de ejemplo (`@Demo`)

- `@Test01`: validación de la pantalla principal.
- `@Test02`: inicio de sesión correcto con credenciales válidas.
- `@Test03`: inicio de sesión fallido con credenciales inválidas (esquema del escenario con 3 casos de prueba).

## Configuración

En `src/test/resources/config.yaml` se configuran los entornos (`INT`, `PRE`), el navegador por defecto (`ChromeLocal`, `FirefoxLocal`, `EdgeLocal`), los argumentos de lanzamiento y los timeouts.

## Cómo ejecutarlo

Se puede lanzar directamente desde `Runner.java` en el IDE o con Maven para ejecutar la suite completa y generar el reporte de Allure:

```bash
mvn clean test -Dtest=Runner -Dmaven.test.failure.ignore=true allure:report