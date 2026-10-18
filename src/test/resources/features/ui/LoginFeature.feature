# language: es
@ui
Característica: Login correcto

  Esquema del escenario: Login correcto
    Dado que estoy en la pagina de login sauce <url>
    Y ingreso el usuario sauce <user>
    Y ingreso la contraseña sauce <pass>
    Cuando selecciono el boton Login Sauce
    Entonces valido que ingreso correctamente en sauce
    Cuando selecciono el producto Sauce Labs Bike Light'
    Y selecciono agregar carro
    Y selecciono checkout
    Y escribo mi nombre "Giovanni Gabriel"
    Y escribo mi Apellido "Quispe Sanchez"
    Y escribo mi ZipPostal <postal>
    Entonces selecciono continuar
    Ejemplos:
      | url                         | user            | pass           | postal |
      | "https://www.saucedemo.com" | "standard_user" | "secret_sauce" | "689797" |
