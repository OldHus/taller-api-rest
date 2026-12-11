# 03 | La vista desde una app: Android con Kotlin

La misma API de Rick and Morty, ahora desde una app con **Retrofit** (cliente HTTP) y **Jetpack Compose** (interfaz). Es la demo en vivo del taller.

## Ábrelo

1. En Android Studio: **File > Open** y selecciona esta carpeta (`03-android-kotlin`).
2. Espera a que termine el **Gradle sync**. La primera vez tarda unos minutos.
3. Dale **Run** en un emulador o en tu celular.

Las dependencias y el permiso de internet ya están configurados.

## Estructura

```
app/src/main/java/co/edu/unal/rickandmorty/
├── data/
│   ├── RickAndMortyApi.kt     # endpoints y cliente Retrofit
│   ├── Character.kt           # modelo del JSON
│   └── RequestLog.kt          # registro de peticiones
├── ui/
│   ├── CharactersViewModel.kt # estado de la pantalla
│   ├── CharactersScreen.kt    # pantalla y panel de peticiones
│   └── TallerTheme.kt         # colores
└── MainActivity.kt            # punto de entrada
```

Es la misma idea de la web con React: **estado, efecto y render**.

## Dependencias

- **Retrofit + Gson:** hace las peticiones y convierte el JSON en objetos de Kotlin.
- **OkHttp logging-interceptor:** muestra las peticiones en Logcat.
- **Coil:** carga imágenes desde una URL.
- **Permiso de internet** en `AndroidManifest.xml`. Sin él, la app no puede llamar a ningún API.

## Ver las peticiones

- **En la app:** el panel **Requests** muestra el código de estado, el método, la ruta y el tiempo.
- **En Logcat:** filtra con `tag:API` para ver una línea por petición, o con `okhttp` para ver los headers y el JSON completo.

## Para la demo

- Pon `RickAndMortyApi.kt` al lado de Postman: `@GET("character")` es la misma petición.
- Toca **Cargar más**: aparece una petición nueva con `?page=2`.
- Activa el modo avión y toca **Cargar más**: aparece una fila roja con `ERR`.
- Abre **App Inspection > Network Inspector** para ver las peticiones con la herramienta de Android Studio.

## Reto

- Crea una pantalla de detalle que use `getCharacter(id)`.
- Agrega un buscador con el query param `name`.