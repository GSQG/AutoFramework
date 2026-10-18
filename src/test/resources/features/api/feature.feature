# language: es
@api
Característica: Pruebas de API con JSONPlaceholder

  Escenario: Obtener un post específico
    Dado que configuro la URL "https://jsonplaceholder.typicode.com/posts/1"
    Cuando realizo una petición GET
    Entonces el código de respuesta debe ser 200
    Y la respuesta debe contener el campo "userId" con valor "1"
    Y la respuesta debe contener el campo "id" con valor "1"
    Y la respuesta debe contener el campo "title"
    Y la respuesta debe contener el campo "body"
    Y el tiempo de respuesta debe ser menor a 5000 milisegundos

  Escenario: Crear un nuevo post
    Dado que configuro la URL "https://jsonplaceholder.typicode.com/posts"
    Y que configuro los headers:
      | Content-Type | application/json |
    Y que configuro el body request:
      """
      {
        "title": "Mi nuevo post",
        "body": "Este es el contenido de mi post",
        "userId": 1
      }
      """
    Cuando realizo una petición POST
    Entonces el código de respuesta debe ser 201
    Y la respuesta debe contener el campo "id"
    Y la respuesta debe contener el campo "title" con valor "Mi nuevo post"

  Escenario: Actualizar un post existente
    Dado que configuro la URL "https://jsonplaceholder.typicode.com/posts/1"
    Y que configuro los headers:
      | Content-Type | application/json |
    Y que configuro el body request:
      """
      {
        "id": 1,
        "title": "Título actualizado",
        "body": "Contenido actualizado",
        "userId": 1
      }
      """
    Cuando realizo una petición PUT
    Entonces el código de respuesta debe ser 200
    Y la respuesta debe contener el campo "title" con valor "Título actualizado"

  Escenario: Eliminar un post
    Dado que configuro la URL "https://jsonplaceholder.typicode.com/posts/1"
    Cuando realizo una petición DELETE
    Entonces el código de respuesta debe ser 200

  Escenario: Obtener todos los posts de un usuario
    Dado que configuro la URL "https://jsonplaceholder.typicode.com/posts"
    Y que configuro los query parameters:
      | userId | 1 |
    Cuando realizo una petición GET
    Entonces el código de respuesta debe ser 200
    Y la respuesta debe ser un array con al menos 1 elemento
    Y cada elemento debe contener el campo "userId" con valor "1"

  Escenario: Obtener comentarios de un post
    Dado que configuro la URL "https://jsonplaceholder.typicode.com/comments"
    Y que configuro los query parameters:
      | postId | 1 |
    Cuando realizo una petición GET
    Entonces el código de respuesta debe ser 200
    Y la respuesta debe ser un array con al menos 1 elemento
    Y cada elemento debe contener el campo "postId" con valor "1"
