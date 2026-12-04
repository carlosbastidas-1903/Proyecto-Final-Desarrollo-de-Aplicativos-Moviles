#  Veterinaria Manager

Aplicación móvil Android desarrollada en **Kotlin** y **Jetpack Compose** bajo el patrón arquitectónico **MVVM**, orientada a la gestión clínica veterinaria mediante monitoreo físico por sensores, persistencia local reactiva y sincronización con servicios web REST.

## Integrantes del Equipo
* **Juan Alejandro Villodres Perdomo**
* **Carlos Bastidas Mora** 
* **Joan Sebastian Gonzales**
---

## Descripción Funcional

La interfaz principal utiliza un `Scaffold` con `NavigationBar` (Material Design 3) que permite alternar entre tres módulos principales conservando el estado de navegación:

1. ** Monitoreo de Actividad Física (Sensores):** Captura en tiempo real los ejes $X, Y, Z$ ($\text{m/s}^2$) y calcula la magnitud resultante mediante `SensorManager` (`TYPE_ACCELEROMETER`). Implementa `DisposableEffect` junto con un observador del ciclo de vida (`LifecycleEventObserver`) para registrar la lectura al entrar a la pantalla y liberarla automáticamente (`onDispose` / `ON_PAUSE`) al cambiar de pestaña o minimizar la app, optimizando el consumo de batería.
2. ** Gestión de Pacientes (Persistencia Local):** Formulario de registro clínico y listado reactivo en `LazyColumn` respaldado por SQLite mediante Room Database. Soporta inserción (`@Insert`), consulta reactiva con `Flow` / `StateFlow` (`@Query`) y eliminación individual de registros (`@Delete`).
3. ** Consultas y Reportes Clínicos (Servicios Web):** Cliente HTTP configurado con Retrofit y `GsonConverterFactory` conectado a una API REST. Ejecuta peticiones asíncronas `@GET` y `@POST` mediante corrutinas, gestionando los estados de interfaz (`Cargando`, `Exito`, `Error`) a través de una `sealed interface`.

---

##  Arquitectura MVVM y Flujo de Datos

```text
┌──────────────────────────────────────────────────────────────────────┐
│                         CAPA DE VISTA (UI)                           │
│  NavView (Scaffold + TopAppBar + NavigationBar + NavHost)            │
│  ├── PantallaSensoresView  ──► SensorManager + DisposableEffect      │
│  ├── PantallaPacientesView ──► collectAsStateWithLifecycle()         │
│  └── PantallaReportesView  ──► Renderizado de ReportesUiState        │
└──────────────────────────────────┬───────────────────────────────────┘
                                   │ Eventos de UI / Observación StateFlow
                                   ▼
┌──────────────────────────────────────────────────────────────────────┐
│                        CAPA VIEWMODEL                                │
│  ├── PacienteViewModel ──► StateFlow<List<PacienteEntity>>           │
│  └── ReportesViewModel ──► StateFlow<ReportesUiState> (Sealed)       │
└───────────────────┬──────────────────────────────┬───────────────────┘
                    │ Corrutinas (viewModelScope)  │
                    ▼                              ▼
┌───────────────────────────────────┐ ┌────────────────────────────────┐
│       DATA / LOCAL (Room)         │ │    DATA / REMOTE (Retrofit)    │
│  AppDatabase ──► PacienteDao      │ │  RetrofitClient ──► ApiService │
│  (@Insert, @Query Flow, @Delete)  │ │  (@GET /posts, @POST /posts)   │
└───────────────────────────────────┘ └────────────────────────────────┘