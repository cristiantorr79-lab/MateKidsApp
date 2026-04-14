# MateKids

Aplicación Android educativa para niños de 8 a 9 años, desarrollada como proyecto final de bootcamp. Su objetivo es ayudar a practicar matemáticas de forma simple, visual e interactiva, con una experiencia amigable para niños y un flujo claro desde el acceso hasta los resultados.

## Objetivo del proyecto

Construir una app móvil en Android que permita:

- registrar e iniciar sesión de usuarios
- mostrar una pantalla de bienvenida
- jugar ejercicios matemáticos
- mostrar resultados claros al finalizar cada nivel
- usar una arquitectura ordenada y defendible para presentación de bootcamp

## Tecnologías utilizadas

- Kotlin
- Jetpack Compose
- MVVM
- Firebase Authentication
- Navigation Compose

## Flujo de la aplicación

Login / Registro → Home → Juego → Resultados

## Funcionalidades principales

- inicio de sesión y registro con Firebase
- validación de campos y mensajes claros en español
- progreso local guardado por usuario
- continuidad desde el último nivel desbloqueado
- niveles con dificultad progresiva
- preguntas escritas en niveles iniciales
- opciones múltiples desde niveles superiores
- retroalimentación pedagógica cuando el niño se equivoca
- pantalla de resultados con puntaje y meta mínima para aprobar
- navegación estable entre pantallas

## Estructura base del proyecto

```text
app/src/main/java/com/cristian/matekidsapps/
├── data
├── ui/navigation
├── ui/screens/login
├── ui/screens/home
├── ui/screens/game
├── ui/screens/result
├── ui/theme
└── viewmodel
```

## Pantallas principales

- LoginScreen
- RegisterScreen
- HomeScreen
- GameScreen
- ResultScreen

## Lógica del juego

MateKids trabaja con niveles de dificultad progresiva. Durante el cierre del proyecto se consolidó una lógica con:

- operaciones de suma, resta, multiplicación y división
- preguntas crecientes por nivel
- criterio de aprobación según cantidad de preguntas
- corrección de ejercicios repetidos dentro del mismo nivel
- opciones múltiples más visuales en niveles superiores
- retroalimentación pedagógica mostrando la respuesta correcta cuando el niño se equivoca

## Cómo ejecutar el proyecto

1. Clona este repositorio.
2. Ábrelo en Android Studio.
3. Sincroniza Gradle.
4. Configura Firebase en tu proyecto.
5. Verifica que el archivo `google-services.json` esté dentro de `app/`.
6. Ejecuta la app en emulador o dispositivo Android.

## Qué se buscó resolver

Muchos niños aprenden mejor cuando el contenido es visual, simple y con retroalimentación inmediata. MateKids busca apoyar ese proceso mediante ejercicios matemáticos adecuados para su edad, una interfaz amigable y una progresión por niveles que incentive el avance.

## Estado del proyecto

Proyecto cerrado funcionalmente para presentación de bootcamp, con flujo completo desde autenticación hasta resultados finales.

## Próximas mejoras posibles

- ranking o sistema de logros
- sonidos y animaciones más completas
- estadísticas de progreso más detalladas
- almacenamiento persistente adicional
- panel para padres o docentes

## Autor

Cristian Torres

Proyecto Final de bootcamp Desarrollo Aplicaciones Moviles Android Trainee

Impartido por Sence dentro del programa Talengo Digital.
