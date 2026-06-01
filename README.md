# JC MVVM
<img width="1254" height="1254" alt="nene_logo" src="https://github.com/user-attachments/assets/426a4a2c-98da-46ff-89cb-1aff3070dbda" />

Aplicacion Android educativa construida con Kotlin, Jetpack Compose y una arquitectura MVVM simple. El proyecto consume la API publica de Imgflip para obtener memes y mostrarlos en una grilla dentro de la pantalla principal.

## Objetivo

El objetivo del proyecto es practicar la separacion de responsabilidades en Android usando MVVM:

- La `Activity` inicializa Compose y monta la pantalla.
- La UI observa un estado inmutable y se redibuja cuando ese estado cambia.
- El `ViewModel` administra el estado de pantalla y ejecuta la carga de datos.
- La capa remota usa Retrofit para consultar una API externa.
- Las entidades representan la respuesta recibida desde el servicio.

Este proyecto esta pensado como material de practica para entender como conectar una pantalla Compose con un `ViewModel`, como exponer estado con `StateFlow` y como consumir datos remotos.

## Que muestra la app

La aplicacion muestra una lista de memes obtenidos desde:
<img width="1236" height="1272" alt="ChatGPT Image 1 jun 2026, 01_17_49 a m" src="https://github.com/user-attachments/assets/6f6d099f-1591-49b6-a72e-6df72e50b2ab" />


Cada item de la grilla presenta:

- La imagen del meme.
- El nombre del meme.
- Un indicador de carga mientras se procesa la peticion inicial.

## Arquitectura

La estructura principal esta organizada por responsabilidad:


### Capas

**View**

`MainActivity` llama a `setContent`, aplica `JCMVVMTheme` y renderiza `MainView`.

`MainView` obtiene una instancia de `MemeViewModel`, observa `uiState` con `collectAsState()` y dibuja la UI segun el estado actual.

**ViewModel**

`MemeViewModel` expone un `StateFlow<MemeUiState>`. Al inicializarse ejecuta `getAllMemes()`, activa el estado de carga, solicita los datos a la capa remota y actualiza la lista de memes cuando recibe una respuesta.

**Model**

`RemoteDatabase` configura Retrofit, crea `MemeService` y llama al endpoint remoto. `MemeService` define la peticion HTTP y las entidades `MemeResponse`, `MemeData` y `Meme` modelan el JSON recibido.

## Relacion entre Activity, Screen y ViewModel

```mermaid
flowchart TD
    A[MainActivity] -->|setContent| B[JCMVVMTheme]
    B --> C[MainView / MemeScreen]
    C -->|viewModel()| D[MemeViewModel]
    D -->|expone StateFlow| E[MemeUiState]
    C -->|collectAsState observa cambios| E
    D -->|getAllMemes| F[RemoteDatabase]
    F -->|Retrofit| G[MemeService]
    G -->|GET /get_memes| H[Imgflip API]
    H -->|MemeResponse| G
    G --> F
    F -->|List<Meme>| D
    D -->|actualiza items e inProgress| E
    E -->|recomposicion| C
    C -->|LazyVerticalGrid| I[ItemMeme]
```

## Flujo de datos

1. `MainActivity` crea la interfaz con Compose.
2. `MainView` obtiene el `MemeViewModel`.
3. `MemeViewModel` inicializa `MemeUiState` y ejecuta la carga de memes.
4. `RemoteDatabase` consulta la API mediante Retrofit.
5. El resultado vuelve al `ViewModel`.
6. El `ViewModel` actualiza el `StateFlow`.
7. `MainView` observa el nuevo estado y Compose recompone la grilla.

## Tecnologias

- Kotlin
- Android
- Jetpack Compose
- Material 3
- ViewModel
- Kotlin Coroutines
- StateFlow
- Retrofit
- Gson Converter
- Coil

## Ejecucion

Desde la raiz del proyecto:

```bash
./gradlew assembleDebug
```

Tambien se puede abrir el proyecto en Android Studio y ejecutar el modulo `app` en un emulador o dispositivo fisico.

## Nota

Este proyecto tiene fines educativos. No esta pensado como una aplicacion comercial ni como una implementacion final de produccion.
