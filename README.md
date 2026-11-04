# Pelisense

Aplicación Android de recomendación de películas basada en el **estado de ánimo** del usuario.

Pelisense propone una experiencia distinta a los catálogos tradicionales: en lugar de buscar por título o género, el usuario responde un cuestionario sobre cómo se siente y qué tipo de experiencia quiere tener. Con esa información la app construye una recomendación personalizada y la presenta en una interfaz oscura de estética *cyber-jewel* (vidrio, cian neón y geometría facetada).

---

## Índice

- [Qué hace la aplicación](#qué-hace-la-aplicación)
  - [Stack tecnológico](#stack-tecnológico)
  - [Arquitectura](#arquitectura)
    - [Capas](#capas)
    - [Flujo de una petición](#flujo-de-una-petición)
    - [Estructura de paquetes](#estructura-de-paquetes)
  - [Navegación](#navegación)
  - [Sistema de diseño](#sistema-de-diseño)
  - [Configuración del entorno](#configuración-del-entorno)
  - [Compilación y ejecución](#compilación-y-ejecución)
  - [Pruebas](#pruebas)
  - [Estado actual y limitaciones conocidas](#estado-actual-y-limitaciones-conocidas)
  - [Licencia](#licencia)

---

## Qué hace la aplicación

El flujo principal es:

1. **Splash** — pantalla de carga animada con el logo de Pelisense.
   2. **Welcome** — inicio de sesión con Google mediante Credential Manager + Firebase Authentication.
   3. **Cuestionario de estado de ánimo** — el usuario indica:
      - Cómo se siente (hasta 12 emociones: feliz, triste, estresado, nostálgico, romántico, etc.).
      - El tono que busca (`POSITIVE` / `DARK`).
      - El nivel de energía (`CALM` / `INTENSE`).
      - Contexto final: si verá la película acompañado, si quiere mejorar su ánimo y si busca algo para pensar.
   4. **Home / catálogo** — película destacada + grilla de recomendaciones "basadas en tu mood", con porcentaje de coincidencia.
   5. **Detalle de película** — sinopsis, géneros, duración, presupuesto, recaudación, reparto de producción e idiomas.
   6. **Mi lista** — películas guardadas por el usuario.
   7. **Perfil** — datos de la cuenta de Google, información de seguridad, historial de sesiones y cierre de sesión.

Las respuestas del cuestionario se modelan en `QuestionerResponse`, que es la entrada prevista para el motor de recomendación.

---

## Stack tecnológico

| Área | Tecnología |
|---|---|
| Lenguaje | Kotlin 2.4.21 |
| UI | Jetpack Compose + Material 3 |
| Navegación | Navigation Compose |
| Inyección de dependencias | Hilt 2.60.1 + KSP |
| Autenticación | Firebase Auth + Credential Manager + Google Identity |
| Red | Retrofit 3 + OkHttp + kotlinx.serialization |
| API de contenido | [TMDB](https://www.themoviedb.org/) (The Movie Database) |
| Concurrencia | Coroutines + Flow (`StateFlow`) |
| Build | Gradle 9.5, AGP 9.3.3, version catalog (`gradle/libs.versions.toml`) |
| Pruebas | JUnit 4, MockK, kotlinx-coroutines-test |

- `minSdk = 26`, `targetSdk = 37`, `compileSdk = 37`
  - `applicationId`: `com.project.pelisense`

---

## Arquitectura

El proyecto sigue una **arquitectura en capas con puertos y adaptadores** (estilo hexagonal) sobre el patrón **MVVM unidireccional** en la capa de presentación.

```
┌──────────────────────────────────────────────────────────────┐
│                       UI (Compose)                           │
│  Screens ──► ViewModels ──► UI State (StateFlow)             │
│      ▲            │                                          │
│      └────────────┘  eventos (sealed interface)              │
└───────────────────────────┬──────────────────────────────────┘
                            │ depende de
┌───────────────────────────▼──────────────────────────────────┐
│                     Domain (núcleo)                          │
│  AuthenticationPort   MoviesPort   UseCases                  │
│  UserData  MoviePreview  MovieDetailed  MoviesFilterData      │
│  QuestionerResponse (Feelings, Tone, EnergyLevel)            │
└───────────────────────────▲──────────────────────────────────┘
                            │ implementado por
┌───────────────────────────┴──────────────────────────────────┐
│                Infrastructure / Network (adaptadores)        │
│  GoogleAuthClient (Firebase + Credential Manager)            │
│  MoviesApi (Retrofit)  ◄──  MovieRepositoryAdapter           │
└──────────────────────────────────────────────────────────────┘
```

### Capas

**1. `domain` — reglas y contratos**

No conoce Android, Firebase ni Retrofit. Define:

- `AuthenticationPort`: contrato de sesión (`signIn`, `signOut`).
  - `MoviesPort`: contrato de catálogo (`filterMovies`, `getMovie`).
  - Modelos de dominio puros: `UserData`, `MoviePreview`, `MovieDetailed`, `MoviePage`, `MoviesFilterData`, `QuestionerResponse`.
  - Casos de uso: `SignInUseCase`, `SignOutUseCase`, `GetProfileDataUseCase`.
  - `AuthenticationException` para errores de sesión.

Los modelos de dominio incluyen propiedades derivadas para la UI (`matchPercentage`, `year`, `duration`, `fullPosterUrl`, etc.), de modo que las pantallas no tengan que formatear datos de la API.

**2. `infrasctucture` / `network` — adaptadores**

- `GoogleAuthClient` implementa `AuthenticationPort` usando `CredentialManager` para obtener el ID token de Google y `FirebaseAuth.signInWithCredential` para crear la sesión. Traduce el `FirebaseUser` a `UserData` y normaliza los errores a `AuthenticationException`.
  - `MoviesApi` declara los endpoints de TMDB:
    - `GET discover/movie` — filtrado por géneros, fecha, rating, votos, orden y página.
    - `GET movie/{id}` — detalle de una película.
    - `GET genre/movie/list` — catálogo de géneros para traducir IDs a nombres.
  - `MovieRepositoryAdapter` implementa `MoviesPort`: llama a la API, mapea DTOs a modelos de dominio y encapsula los errores.

**3. `ui` — presentación**

- **Screens**: composables sin lógica de negocio (`SplashScreen`, `WelcomeScreen`, `QuestionnaireScreen`, `HomeScreen`, `MovieDetailsScreen`, `MyListScreen`, `ProfileScreen`).
  - **ViewModels**: exponen `StateFlow` y reciben eventos.
    - `SignInViewModel`: ejecuta `SignInUseCase`, guarda el usuario en `UserDataStore` y emite `SignInState`.
    - `ProfileViewModel`: carga el perfil y ejecuta el cierre de sesión; emite `ProfileUIState`.
    - `QuestionnaireViewModel`: mantiene `QuestionerResponse` y reacciona a `QuestionnaireEvent`.
  - **UI state**: `SignInState`, `ProfileUIState`.
  - **Componentes reutilizables**: `CyberButton`, `CyberOutlinedButton`, `CyberGlassCard`, `CyberBadge`, `CyberChip`, `CyberTopBar`, `CyberBottomBar`, `LaserDivider`, secciones del cuestionario y tarjetas de perfil.
  - **Tema**: paleta, tipografía y formas del sistema *Cyber-Jewel*.

**4. `di` — composición**

- `MyApp` con `@HiltAndroidApp`.
  - `AuthenticationPortProvider` enlaza `AuthenticationPort` → `GoogleAuthClient`.
  - `NetworkModule` construye `OkHttpClient` (con interceptor que añade el token de TMDB) y `MoviesApi` (Retrofit + kotlinx.serialization).

**5. `global_states` — estado compartido**

`UserDataStore` es un singleton con un `StateFlow<UserData?>` que actúa como fuente de verdad de la sesión entre login, perfil y logout.

### Flujo de una petición

**Inicio de sesión**

```mermaid
sequenceDiagram
    participant UI as WelcomeScreen
    participant VM as SignInViewModel
    participant UC as SignInUseCase
    participant Auth as GoogleAuthClient
    participant FB as FirebaseAuth
    participant Store as UserDataStore

    UI->>VM: signIn()
    VM->>UC: execute()
    UC->>Auth: signIn()
    Auth->>Auth: CredentialManager.getCredential()
    Auth->>FB: signInWithCredential(idToken)
    FB-->>Auth: FirebaseUser
    Auth-->>UC: UserData
    UC-->>VM: UserData
    VM->>Store: updateUserData(user)
    VM-->>UI: SignInState (sesión exitosa)
    UI->>UI: navegar al cuestionario
```

**Catálogo (contrato ya definido, aún no conectado a la UI)**

```mermaid
sequenceDiagram
    participant UI as Pantalla
    participant Port as MoviesPort
    participant Repo as MovieRepositoryAdapter
    participant API as MoviesApi (TMDB)

    UI->>Port: filterMovies(MoviesFilterData)
    Port->>Repo: filterMovies(...)
    Repo->>API: GET discover/movie
    API-->>Repo: MoviesPageDto
    Repo-->>UI: MoviePage (modelos de dominio)
```

### Estructura de paquetes

```
app/src/main/java/com/project/pelisense/
├── MainActivity.kt              # Activity única, Compose + Hilt
├── MyApp.kt                     # Application @HiltAndroidApp
├── di/                          # Módulos de Hilt
│   ├── AuthenticationPortProvider.kt
│   └── NetworkModule.kt
├── domain/
│   ├── AuthenticationPort.kt    # Puerto de autenticación
│   ├── MoviesPort.kt            # Puerto de películas
│   ├── data/                    # Modelos de dominio + SampleData
│   ├── exceptions/
│   └── ...
├── global_states/
│   └── UserDataStore.kt         # Sesión compartida (StateFlow)
├── infrasctucture/
│   └── firebase/GoogleAuthClient.kt
├── network/
│   └── movies/
│       ├── MoviesApi.kt
│       ├── MovieRepositoryAdapter.kt
│       └── dto/                 # DTOs de TMDB
├── usecases/
│   ├── auth/                    # SignIn, SignOut
│   └── profile/                 # GetProfileData
└── ui/
    ├── components/              # Design system + secciones
    ├── events/                  # QuestionnaireEvent
    ├── navigation/              # PelisenseNavHost, PelisenseRoutes
    ├── screens/
    ├── theme/
    ├── ui_states/
    └── view_models/
```

---

## Navegación

El grafo se define en `ui/navigation/PelisenseNavHost.kt` y las rutas en `PelisenseRoutes`:

```
splash → welcome → questionnaire → home ⇄ details/{movieId}
                                     ⇄ my_list
                                     ⇄ profile → (sign out) → welcome
```

La barra inferior (`CyberBottomBar`) usa `CyberTab` con cuatro destinos: **Mood** (cuestionario), **Explore** (home), **History** (mi lista) y **Profile**.

Al cerrar sesión se navega a `welcome` limpiando toda la pila (`popUpTo(0) { inclusive = true }`).

---

## Sistema de diseño

La identidad visual está documentada en [`design.md`](design.md) y se implementa en `ui/theme/`.

- **Estética**: *Cyber-Jewel* / *Digital Crystal* — solo modo oscuro, vidrio, brillo y geometría facetada.
  - **Colores**: fondo teal casi negro (`#021616`), primario cian (`#46E5E5`) y acento brillante (`#88FFFF`).
  - **Tipografía**: monoespaciada para títulos y etiquetas (`TechFontFamily`), sans-serif para cuerpo.
  - **Formas**: `ChamferedShape` recorta esquinas en 45°, en lugar de bordes redondeados. Helpers: `cyberCardShape`, `cyberButtonShape`, `DiamondShape`.
  - **Componentes**: `CyberGlassCard` (fondo translúcido + borde "light-catch"), `CyberButton` (relleno cian, esquina recortada), `CyberChip`, `CyberBadge`, `LaserDivider` (degradado transparente → cian → transparente).

---

## Configuración del entorno

### Requisitos

- Android Studio con soporte para AGP 9.3.3 (JDK 17 o superior para ejecutar Gradle).
  - SDK de Android 37 instalado.
  - Proyecto de Firebase con **Google Sign-In** habilitado.
  - Cuenta y API key de [TMDB](https://developer.themoviedb.org/docs/getting-started).

### 1. `local.properties`

Crea o edita `local.properties` en la raíz del proyecto. Este archivo está en `.gitignore` y **no debe commitearse**:

```properties
sdk.dir=/ruta/a/Android/Sdk

# Base de la API de TMDB (con o sin slash final; el módulo lo normaliza)
TMDB_BASE_URL=https://api.themoviedb.org/3/

# API Read Access Token (v4) de TMDB
AUTHENTICATION_TOKEN=tu_token_de_tmdb
```

Ambos valores se inyectan como `BuildConfig.TMDB_BASE_URL` y `BuildConfig.AUTHENTICATION_TOKEN` en `app/build.gradle.kts`.

### 2. Firebase

Coloca `google-services.json` en `app/` (ya existe una copia local en el repositorio de trabajo). El proyecto debe incluir:

- Un cliente Android con el `applicationId` `com.project.pelisense`.
  - La huella SHA-1 del keystore de desarrollo registrada (necesaria para Google Sign-In).
  - El **Web client ID** de OAuth configurado en `app/src/main/res/values/strings.xml` como `web_client_id`.

> El `web_client_id` está actualmente embebido en `strings.xml`. Para producción conviene moverlo a `local.properties`/`BuildConfig` o a un secreto de CI.

### 3. Permisos

La app no declara permisos explícitos en `AndroidManifest.xml`; el acceso a red lo aporta la librería de Firebase/OkHttp mediante el manifiesto fusionado. El login con Google se apoya en Google Play Services.

---

## Compilación y ejecución

```bash
# Compilar el APK de debug
./gradlew :app:assembleDebug

# Instalar en un dispositivo/emulador conectado
./gradlew :app:installDebug

# Abrir en Android Studio
# File > Open > seleccionar la raíz del proyecto
```

El proyecto usa *configuration cache* (`org.gradle.configuration-cache=true`). Si un cambio en la configuración de Gradle no se refleja, ejecuta con `--no-configuration-cache`.

---

## Pruebas

```bash
# Pruebas unitarias
./gradlew :app:testDebugUnitTest

# Pruebas instrumentadas (requieren dispositivo/emulador)
./gradlew :app:connectedDebugAndroidTest
```

Existen pruebas de ejemplo (`ExampleUnitTest`, `ExampleInstrumentedTest`) y una prueba de caso de uso en `app/src/test/.../GetProfileDataUseCaseTest.kt`.

---

## Estado actual y limitaciones conocidas

El proyecto está en desarrollo activo. La autenticación y la navegación están funcionales; el catálogo real todavía no está conectado de extremo a extremo.

- **Datos de muestra en la UI**: `HomeScreen`, `MovieDetailsScreen` y `MyListScreen` renderizan `SampleData` (películas ficticias como *NEON HORIZON*) en lugar de consumir `MoviesPort`. El detalle de película se resuelve buscando por ID dentro de `SampleData`.
  - **Recomendación no implementada**: el cuestionario captura `QuestionerResponse`, pero "Generar recomendaciones" solo navega al home; aún no transforma emociones/tono/energía en un `MoviesFilterData`.
  - **`MoviesPort` sin binding**: `NetworkModule` provee `MoviesApi`, pero no existe un `@Binds`/`@Provides` que exponga `MovieRepositoryAdapter` como `MoviesPort`.
  - **Mapeo de TMDB incompleto**: `MovieResponseDto.date` espera `LocalDate` sin `@SerialName("release_date")` ni un `Serializer` registrado, por lo que la deserialización fallará tal como está. `MovieRepositoryAdapter` además carga géneros en su `init` con `runBlocking`, lo que bloquea el hilo de creación.
  - **Token duplicado**: el `Authorization` se añade tanto en el interceptor de `NetworkModule` como con `@Headers` en `MoviesApi`.
  - **Prueba desactualizada**: `GetProfileDataUseCaseTest` referencia `authenticationPort.getCurrentUser()` y un constructor de `GetProfileDataUseCase` con dos argumentos; la implementación actual usa `UserDataStore` y `@ApplicationContext`, por lo que la prueba no compila.
  - **Perfil frágil**: `ProfileScreen` hace `state.userData!!`; si la carga falla, la pantalla lanza una excepción en lugar de mostrar el `errorMessage`.
  - **Idioma mezclado**: hay textos en español e inglés dentro de los composables; solo una parte está en `strings.xml`.
  - **Typo de paquete**: `infrasctucture` (debería ser `infrastructure`). Renombrarlo requiere actualizar imports y el módulo de Hilt.

### Próximos pasos sugeridos

1. Conectar `MoviesPort` a `HomeScreen` y `MovieDetailsScreen` con sus ViewModels.
   2. Implementar el motor de recomendación `QuestionerResponse → MoviesFilterData`.
   3. Persistir "Mi lista" (Room o Firestore) y el historial.
   4. Corregir el mapeo de DTOs y añadir manejo de errores/estados de carga en la UI.
   5. Completar la suite de pruebas y añadir CI.

---

## Licencia

Distribuido bajo licencia **MIT**. Consulta [`LICENSE`](LICENSE) para más detalles.

Copyright (c) 2026 Sebastian Berrio.
