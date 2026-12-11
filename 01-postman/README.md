# 01 | Explora el API con Postman

**Objetivo:** ver un request "desnudo", sin código de por medio.

## Haz esto

1. En Postman, haz clic en **Import** y arrastra el archivo [`rick-and-morty.postman_collection.json`](rick-and-morty.postman_collection.json).
      - Si estás en la web de GitHub: abre el archivo, haz clic en **Raw** y copia la URL. En Postman, **Import > Link** y pégala.
2. Abre la colección **Taller API REST | Rick and Morty** y ejecuta los requests en orden con **Send**.
3. En cada respuesta, mira tres cosas: el **código de estado**, el **tiempo** y el **body**.

| # | Request | Qué aprendes |
|---|---|---|
| 1 | `GET /character` | Lista paginada: `info` + `results` |
| 2 | `GET /character/1` | Un recurso por su id |
| 3 | `GET /character/?name=rick&status=alive` | Filtros con query params |
| 4 | `GET /character/?page=2` | Paginación |
| 5 | `GET /character/99999` | Provocar un 404 a propósito |
| 6 | `GET /episode/1` | Otro recurso, misma lógica |

## ¿Qué pasó?

- La base URL está guardada en la variable `{{baseUrl}}`. Si mañana cambia el servidor, la cambias en un solo lugar.
- Cada request trae **tests** (pestaña *Tests* o *Scripts*). Mira la pestaña **Test Results** de la respuesta: Postman verifica solo que el código sea el esperado.
- En el request 5 el servidor responde `404` y te explica el error en el body. Un buen API siempre te dice qué salió mal.

## Reto

- Busca a todos los personajes que se llamen "morty" y estén muertos.
- ¿Cuántas páginas de episodios hay? (Pista: `GET /episode` y mira `info.pages`).
- Ejecuta toda la colección de una vez con **Run collection**.
