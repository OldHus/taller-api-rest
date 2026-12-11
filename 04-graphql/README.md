# 04 | Pide solo lo que necesitas con GraphQL

**Duración: 10 minutos**

## 1. Antes de comenzar

En los pasos anteriores usaste REST: un endpoint por recurso, y el servidor decide qué datos te devuelve. GraphQL es otro protocolo para consumir APIs: hay un solo endpoint y tú decides exactamente qué campos quieres.

La API de Rick and Morty tiene las dos versiones, así que puedes comparar con los mismos datos.

### Lo que aprenderás

- Qué es una query de GraphQL y cómo se escribe.
- En qué se diferencia de un request REST.
- Cómo traer datos relacionados en un solo request.
- Cómo filtrar y paginar con GraphQL.

### Lo que necesitarás

- Un navegador web.
- Haber hecho el paso 01 (Postman).

## 2. Abre el playground

**Duración: 1 minuto**

Abre <https://rickandmortyapi.com/graphql> en el navegador.

El playground tiene dos paneles: a la izquierda escribes la query y a la derecha ves la respuesta. Todas las queries van al mismo endpoint: `/graphql`.

## 3. Escribe tu primera query

**Duración: 2 minutos**

Pega esta query en el panel izquierdo y haz clic en **Play**:

```graphql
query {
  character(id: 1) {
    name
    status
  }
}
```

Deberías ver esta respuesta:

```json
{
  "data": {
    "character": {
      "name": "Rick Sanchez",
      "status": "Alive"
    }
  }
}
```

La respuesta tiene la misma forma que la query: pediste `name` y `status`, y solo llegaron `name` y `status`.

## 4. Compara con REST

**Duración: 2 minutos**

En Postman, vuelve a ejecutar el request **2. Un personaje por id** (`GET /character/1`) y compara las dos respuestas.

| REST | GraphQL |
|---|---|
| Un endpoint por recurso (`/character/1`, `/episode/1`) | Un solo endpoint (`/graphql`) |
| El servidor decide qué campos devuelve: 12 en este caso | Tú decides qué campos pides: 2 en este caso |
| Personaje y sus episodios: varios requests | Personaje y sus episodios: un solo request |

> **Nota:** en una app móvil esta diferencia importa. Menos datos significa menos consumo del plan de datos y pantallas que cargan más rápido.

## 5. Trae datos relacionados

**Duración: 2 minutos**

Con REST, para saber en qué episodios aparece Rick tendrías que pedir el personaje y luego un request por cada episodio. Con GraphQL lo pides todo junto:

```graphql
query {
  character(id: 1) {
    name
    episode {
      name
      episode
    }
  }
}
```

Ejecútala. Deberías ver el nombre de Rick y la lista de sus episodios, con el nombre y el código de cada uno (por ejemplo `S01E01`), en una sola respuesta.

## 6. Filtra y pagina

**Duración: 2 minutos**

Los filtros y la página van como argumentos de la query. Esta busca los personajes vivos que se llamen "morty":

```graphql
query {
  characters(page: 1, filter: { name: "morty", status: "alive" }) {
    info {
      count
      pages
    }
    results {
      name
      species
    }
  }
}
```

Es el mismo filtro que usaste en Postman con `?name=rick&status=alive`, pero escrito como parte de la query.

## 7. ¡Felicitaciones!

Hiciste tus primeras queries de GraphQL y las comparaste con REST usando los mismos datos.

### Lo que aprendiste

- Una query de GraphQL describe la forma exacta de la respuesta.
- GraphQL usa un solo endpoint; REST usa uno por recurso.
- Con GraphQL puedes traer datos relacionados en un solo request.
- Ninguno es mejor en todo: REST es más simple y fácil de cachear; GraphQL da más control al cliente.

### Próximos pasos

- Trae el nombre y el tipo de la ubicación (`location`) de Rick.
- Haz la misma query desde Postman: crea un request `POST` a `https://rickandmortyapi.com/graphql` y en **Body** elige **GraphQL**.

### Más información

- [Introducción a GraphQL (graphql.org)](https://graphql.org/learn/)
- [Documentación de la API de Rick and Morty](https://rickandmortyapi.com/documentation/#graphql)