# 05 | El mundo real tiene llaves: Spotify

**Guía de la demo en vivo | 10 minutos**

Las APIs de los pasos anteriores son públicas. La mayoría de APIs reales piden autenticación. En esta demo, una página web inicia sesión con Spotify, obtiene un **access token** y lo usa para buscar música.

> **Importante:** desde febrero de 2026, una app de Spotify en el nivel **Personal** necesita que el dueño tenga **Spotify Premium** y admite máximo **5 usuarios autorizados**. Por eso es una demo del presentador y no un ejercicio para todo el grupo.

## 1. Qué se muestra

- El login con **OAuth 2.0 y PKCE**.
- El token viajando en el header `Authorization: Bearer <token>`.
- La diferencia entre un **401** (no sabe quién eres) y un **403** (sabe quién eres, pero no tienes permiso).
- Un buscador de canciones, artistas y álbumes con el reproductor de Spotify.

**Requisitos:** una cuenta de **Spotify Premium** y Python 3 o VS Code con la extensión *Live Server*.

## 2. Crea la app en Spotify

**Antes del taller | 5 minutos**

1. Entra a <https://developer.spotify.com/dashboard> con tu cuenta Premium y acepta los términos.
2. Haz clic en **Create app** y completa:
   - **App name:** `Taller API REST`
   - **Redirect URI:** `http://127.0.0.1:5500/` (exacta, con la barra final; Spotify no acepta `localhost`)
   - **APIs used:** Web API
3. Abre la app y copia el **Client ID**. No necesitas el Client Secret.
4. En **User Management**, agrega el correo de tu cuenta de Spotify y, si quieres, los de hasta 4 personas más.

En la información de la app debería aparecer **Web API tier: Personal**.

## 3. Configura la página

Copia el archivo de ejemplo:

```bash
cd 05-spotify
cp config.example.js config.js
```

Abre `config.js` y pega tu Client ID:

```js
window.SPOTIFY_CONFIG = {
  clientId: 'TU_CLIENT_ID',
  redirectUri: 'http://127.0.0.1:5500/',
}
```

> **Nota:** `config.js` está en `.gitignore`, así que no se sube a GitHub. Nunca subas tus credenciales a un repositorio.

## 4. Ejecuta la página

La página tiene que abrirse exactamente en `http://127.0.0.1:5500/`. Usa una de estas opciones:

- **Python:** `python -m http.server 5500 --bind 127.0.0.1` (en Windows también sirve `py` en vez de `python`)
- **VS Code:** clic derecho en `index.html` > *Open with Live Server*. Si abre `localhost`, cambia la URL a `127.0.0.1`.

Abre <http://127.0.0.1:5500/>, inicia sesión y busca algo. Si en el panel de peticiones todo sale en **200**, la demo está lista.

> **Tip:** abre <https://open.spotify.com> e inicia sesión en el mismo navegador. Así el reproductor suena completo y no solo 30 segundos.

## 5. Guion de la demo

1. **Sin token:** muestra la página antes de iniciar sesión. Sin token, el API no responde.
2. **Login:** haz clic en *Iniciar sesión con Spotify*. Spotify pide permiso (los *scopes*) y vuelve a la página con un `code` en la URL.
3. **Token:** en el panel de peticiones aparece el `POST /api/token`, que cambió el `code` por un access token.
4. **Peticiones autenticadas:** busca un artista. Abre DevTools > Network y muestra el header `Authorization: Bearer ...`. Una sola búsqueda trae canciones, artistas y álbumes (`type=track,artist,album`).
5. **Reproduce:** haz clic en una tarjeta y usa **Abrir en Spotify**. El reproductor es un *embed* público de Spotify: no usa el token. El token solo protege la búsqueda.
6. **El 403 en vivo:** cierra sesión y pide a un voluntario que no esté en *User Management* que inicie sesión con su cuenta. La página muestra **403 Forbidden**.

## 6. Solución de problemas

| Error | Causa probable |
|---|---|
| `INVALID_CLIENT: Invalid redirect URI` | La Redirect URI del dashboard no es idéntica a la de `config.js` |
| `403` con tu propia cuenta | Tu correo no está en *User Management* o la cuenta no es Premium |
| `401` | El token venció (dura una hora). Vuelve a iniciar sesión |
| "Falta configurar config.js" | No copiaste `config.example.js` a `config.js` |
| La página carga una versión vieja | Recarga con **Ctrl + Shift + R** |

## 7. Más información

- [Flujo Authorization Code con PKCE (Spotify)](https://developer.spotify.com/documentation/web-api/tutorials/code-pkce-flow)
- [Niveles de acceso de la Web API (Spotify)](https://developer.spotify.com/personal/documentation/web-api/concepts/access-tiers)
- [Códigos de estado HTTP (MDN)](https://developer.mozilla.org/es/docs/Web/HTTP/Status)