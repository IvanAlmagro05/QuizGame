# QuizGame 🎮

QuizGame es una aplicación de Android sencilla y divertida diseñada para jugar con amigos. Permite a múltiples jugadores competir respondiendo preguntas de cultura general y ver quién obtiene la mayor puntuación.

## Características ✨

- **Multijugador:** Soporta hasta 6 jugadores por partida.
- **Sistema de Turnos:** El juego alterna automáticamente entre los jugadores registrados.
- **Progreso Visual:** Incluye una barra de progreso para seguir el avance del juego.
- **Resultados en Tiempo Real:** Al finalizar todas las preguntas, se muestra un resumen con los puntos obtenidos por cada participante.
- **Interfaz Moderna:** Utiliza componentes de Material Design para una experiencia de usuario fluida.

## Estructura del Proyecto 📁

- `MainActivity`: Pantalla de inicio donde se registran los nombres de los jugadores.
- `GameActivity`: El núcleo del juego, donde se presentan las preguntas y se gestionan los turnos.
- `ResultActivity`: Pantalla final que muestra el ranking de puntuaciones.
- `Pregunta`: Modelo de datos para las preguntas, opciones y respuesta correcta.

## Tecnologías Utilizadas 🛠️

- **Lenguaje:** Kotlin
- **Interfaz:** XML con Material Components.
- **Arquitectura:** Activity-based.
- **Componentes Clave:**
    - `ChipGroup` para la selección de respuestas.
    - `ProgressBar` para el seguimiento del juego.
    - `Intent` para el paso de datos entre pantallas.

## Cómo Jugar 🚀

1. Al abrir la app, introduce los nombres de los jugadores (mínimo 1).
2. Pulsa "Empezar Juego".
3. Responde a las preguntas seleccionando una opción y pulsando "Responder".
4. ¡Al terminar, descubre quién es el ganador en la pantalla de resultados!

---
Desarrollado con ❤️ en Android Studio.