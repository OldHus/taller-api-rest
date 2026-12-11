# Taller API REST | Computer Society UNAL

Cómo se hablan las aplicaciones: teoría, práctica y lo que pasa en la industria.

**Viernes 11 de diciembre de 2026 | 2:00–4:00 p. m. | Edificio Guillermina Uribe Bone (453), Salón 303**

---

## La idea

Vamos a consumir la misma API desde tres clientes distintos. Así se ve que **el API no sabe ni le importa quién lo llama**.

| Cliente | Qué representa |
|---|---|
| Postman | La lógica: el request tal cual |
| Web con React | La vista desde un sitio web |
| Android con Kotlin | La vista desde una app (demo en vivo) |

Usamos la [API de Rick and Morty](https://rickandmortyapi.com): gratis, sin clave y sin registro.

## Antes de empezar

- [ ] Portátil con navegador
- [ ] Una cuenta en [Postman](https://www.postman.com) (sirve la versión web, no hay que instalar nada)
- [ ] Opcional: [Node.js](https://nodejs.org) 20.19 o superior. Si no lo tienes, el paso 02 corre en el navegador con StackBlitz

## Los pasos

| Paso | Tipo | Qué vas a hacer |
|---|---|---|
| [00](#00--prepárate) | | Prepárate |
| [01 Postman](01-postman/) | Codelab | La lógica: explora el API sin código |
| [02 Web con React](02-web-react/) | Codelab | La vista desde un sitio web: construye tu web |
| [03 Android con Kotlin](03-android-kotlin/) | Demo | La vista desde una app |
| [04 GraphQL](04-graphql/) | Codelab | Otro protocolo: pide solo lo que necesitas |
| [05 Spotify](05-spotify/) | Demo | APIs con autenticación (OAuth) |
| [Retos](retos/) | | Llévatelo a casa |

Los **codelabs** los haces tú en tu portátil. Las **demos** las muestra el presentador en vivo.

### 00 | Prepárate

1. Abre [Postman web](https://web.postman.co) e inicia sesión.
2. Abre en tu navegador: <https://rickandmortyapi.com/api/character/1>

**¿Qué pasó?** Acabas de hacer tu primer request. El navegador hizo un `GET` y el servidor respondió con un JSON. Eso es todo un API REST.

---

## Para seguir aprendiendo

- [Lista de APIs gratis](https://github.com/public-apis/public-apis)
- [Postman Academy](https://academy.postman.com)
- [PokeAPI](https://pokeapi.co)
- [MDN: HTTP](https://developer.mozilla.org/es/docs/Web/HTTP)

**IEEE Computer Society UNAL | Universidad Nacional de Colombia, sede Bogotá**