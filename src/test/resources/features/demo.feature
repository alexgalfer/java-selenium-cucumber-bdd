#language: es
@web @Demo
Característica: Demo framework Java-Selenium-Cucumber-BDD

  Antecedentes:
    Dado que accedo a la pagina de inicio

  @Test01
  Escenario: Validación de la pantalla principal
    Entonces valido que estoy en la página principal
    Y valido diferentes apartados de la página

  @Test02
  Escenario: Inicio de sesión exitoso con credenciales válidas
    Cuando inicio sesión con el usuario "standard_user" y contraseña "secret_sauce"
    Entonces valido que accedo al catálogo de productos

  @Test03
  Esquema del escenario: Inicio de sesión fallido con credenciales inválidas
    Cuando inicio sesión con el usuario "<usuario>" y contraseña "<password>"
    Entonces valido que se muestra el mensaje de error "<mensaje>"

    Ejemplos:
      | usuario         | password     | mensaje                                                     |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out.                       |
      | standard_user   | clave_mal    | Username and password do not match any user in this service |
      |                 | secret_sauce | Username is required                                        |
