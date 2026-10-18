# language: es
@api @auth
Característica: Gestión de productos
  Antecedentes:
    Dado que me autentico en la plataforma "auth"
  Escenario: Consultar producto
    Y que configuro la URL "https://dummyjson.com/products/1"
    Cuando realizo una petición GET
    Entonces el código de respuesta debe ser 200
    Y la respuesta debe contener el campo "id" con valor "1"

  Escenario: Consultar carrito
    Y que configuro la URL "https://dummyjson.com/carts/1"
    Cuando realizo una petición GET
    Entonces el código de respuesta debe ser 200