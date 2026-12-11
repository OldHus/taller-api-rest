# 02 | Construye tu web con React

**Duración: 20 minutos**

## 1. Antes de comenzar

En el paso anterior consumiste la API de Rick and Morty desde Postman. Ahora vas a hacer exactamente el mismo request, pero desde una página web.

### Lo que compilarás

Una página web que pide la lista de personajes a la API y los muestra como tarjetas, con foto, nombre, estado y especie.

### Lo que aprenderás

- Cómo hacer un request `GET` desde JavaScript con `fetch`.
- Cómo guardar la respuesta en el estado de un componente con `useState`.
- Cómo pedir datos cuando carga la página con `useEffect`.
- Cómo convertir una lista de JSON en componentes con `.map()`.

### Lo que necesitarás

- Un navegador web.
- Conocimientos básicos de HTML y JavaScript.
- **Opcional:** [Node.js](https://nodejs.org) 20.19 o superior y un editor como VS Code. Si no los tienes, puedes hacer todo en el navegador con StackBlitz.

## 2. Obtén el código

**Duración: 3 minutos**

El código está en dos carpetas:

| Carpeta | Contenido |
|---|---|
| `inicio/` | El código inicial. Aquí trabajas tú. |
| `final/` | La solución completa, por si te atrasas. |

### Opción A: en el navegador

Abre el proyecto en StackBlitz. No necesitas instalar nada.

[![Abrir en StackBlitz](https://developer.stackblitz.com/img/open_in_stackblitz.svg)](https://stackblitz.com/github/OldHus/taller-api-rest/tree/main/02-web-react/inicio)

### Opción B: en tu computador

```bash
git clone git clone https://github.com/OldHus/taller-api-rest.git
cd taller-api-rest/02-web-react/inicio
npm install
npm run dev
```

Abre <http://localhost:5173> en el navegador.

### Ejecuta la app inicial

Deberías ver el título **Personajes de Rick and Morty** y el mensaje **Aún no hay personajes. Completa los TODO 1 y 2.**

Abre el archivo `src/App.jsx`. Ahí están los tres TODO que vas a completar en este codelab.

## 3. Crea el estado

**Duración: 3 minutos**

El estado es la "caja" donde el componente guarda datos que pueden cambiar. Cuando el estado cambia, React vuelve a dibujar la página.

En `src/App.jsx`, busca el **TODO 1** y reemplaza esta línea:

```jsx
const personajes = [] // TODO 1: reemplaza esta línea
```

por esta:

```jsx
const [personajes, setPersonajes] = useState([])
```

- `personajes` es la lista actual. Empieza vacía: `[]`.
- `setPersonajes` es la función para cambiarla.

Guarda el archivo. La página no cambia todavía: la caja existe, pero está vacía.

## 4. Pide los datos a la API

**Duración: 5 minutos**

Ahora vas a hacer el mismo `GET` que hiciste en Postman. Lo pones dentro de `useEffect` para que se ejecute una sola vez, cuando carga la página.

Busca el **TODO 2**, dentro del `useEffect`, y reemplaza el comentario `// TODO 2: pide los datos aquí` por:

```jsx
fetch(URL)
  .then((res) => res.json())
  .then((data) => setPersonajes(data.results))
```

- `fetch(URL)` hace el request `GET` a `https://rickandmortyapi.com/api/character`.
- `res.json()` convierte la respuesta en un objeto de JavaScript.
- `data.results` es la lista de personajes, la misma que viste en el body de Postman.

Guarda el archivo. El mensaje desaparece, pero todavía no hay tarjetas: los datos ya llegaron, pero nadie los está dibujando.

### Comprueba el request

Abre las herramientas de desarrollador del navegador (F12) y ve a la pestaña **Network**. Recarga la página y busca el request a `character`. Haz clic en él y mira la pestaña **Response**: es el mismo JSON que viste en Postman.

## 5. Dibuja las tarjetas

**Duración: 5 minutos**

El último paso es convertir cada objeto de la lista en una tarjeta.

Busca el **TODO 3**, dentro de `<section className="grid">`, y reemplaza el comentario `{/* TODO 3: dibuja una tarjeta por cada personaje */}` por:

```jsx
{personajes.map((p) => (
  <Card key={p.id} nombre={p.name} foto={p.image} estado={p.status} especie={p.species} />
))}
```

- `.map()` recorre la lista y devuelve una tarjeta por cada personaje.
- `key={p.id}` le ayuda a React a identificar cada tarjeta.
- Los demás datos (`name`, `image`, `status`, `species`) son campos del JSON.

### Ejecuta la app

Guarda el archivo. Deberías ver 20 tarjetas con los personajes de Rick and Morty.

> **Nota:** `Card.jsx` solo dibuja los datos que recibe y no sabe nada de la API. Separar la vista de la lógica permite cambiar una sin tocar la otra.

## 6. ¡Felicitaciones!

Creaste una página web que consume una API REST. El request que hace tu página es el mismo que hiciste en Postman: **la API no sabe ni le importa quién la llama**.

### Lo que aprendiste

- Hacer un request `GET` con `fetch`.
- Guardar la respuesta en el estado con `useState`.
- Pedir datos al cargar la página con `useEffect`.
- Convertir una lista de JSON en componentes con `.map()`.

### Si te atrasaste

Copia el contenido de `final/src/App.jsx` en tu `inicio/src/App.jsx` y continúa con el siguiente paso del taller.

### Próximos pasos

- **Estados de carga y error:** muestra "Cargando…" mientras llega la respuesta y un mensaje si algo falla. La carpeta `final/` ya lo hace; revísala.
- **Buscador:** agrega un `<input>` y usa el query param `?name=` para filtrar.
- **Paginación:** agrega botones "Anterior" y "Siguiente" con `data.info.prev` y `data.info.next`.

### Más información

- [Usar la API Fetch (MDN)](https://developer.mozilla.org/es/docs/Web/API/Fetch_API/Using_Fetch)
- [useState (documentación de React)](https://es.react.dev/reference/react/useState)
- [useEffect (documentación de React)](https://es.react.dev/reference/react/useEffect)
- [Documentación de la API de Rick and Morty](https://rickandmortyapi.com/documentation)