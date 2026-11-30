Ejercicio 3: Marcador de Puntuación para Videojuego Sencillo

Contexto del problema: Un videojuego arcade en consola de texto necesita que la puntuación acumulada del jugador sea mostrada simultáneamente en la pantalla principal de juego y en un registro histórico de récords al finalizar cada nivel.

Objetivo de aprendizaje: Utilizar el patrón Observer para canalizar eventos de cambio de puntuación hacia múltiples receptores independientes de manera ordenada.

Requisitos funcionales:

Disparar una actualización cada vez que el jugador sume puntos al destruir un obstáculo o recolectar un objeto.

Enviar el valor numérico actualizado de manera simultánea al componente visual de juego y al sistema de récords registrados como oyentes.

Restricciones técnicas:

La lógica de puntuación del juego no debe contener llamadas directas a las clases de renderizado de pantalla o persistencia de récords.

La suscripción y desuscripción de los componentes oyentes debe poder realizarse de forma dinámica durante la ejecución.

RESOLUCION
Patron de diseño:Observer
Lenguaje de Programación:JAVA
Explicación de la aplicación:
Se implementó el patrón Observer mediante un marcador que funciona como sujeto observable y dos componentes que actúan como observadores.

Código Clave

SISTEMA FUNCIONANDO:

<img width="498" height="409" alt="image" src="https://github.com/user-attachments/assets/0bdaf7ac-575d-4c8b-b444-5753b759058a" />
<img width="478" height="548" alt="image" src="https://github.com/user-attachments/assets/1beee437-f573-4c12-a086-429d3268da46" />
<img width="458" height="309" alt="image" src="https://github.com/user-attachments/assets/08dd2886-647e-479f-8631-c2140126b80f" />

DIAGRAMAUML:

<img width="1108" height="860" alt="MarcadorPuntuacion-Ejercicio_3___Marcador_de_Puntuación" src="https://github.com/user-attachments/assets/5668744b-4354-40ff-b6f4-646748dba0af" />

MAIN:

<img width="638" height="587" alt="image" src="https://github.com/user-attachments/assets/655d52ce-8441-40f7-81f5-262260b6a8c8" />
<img width="807" height="566" alt="image" src="https://github.com/user-attachments/assets/2cb2c5ea-3594-4782-ba4a-691fa6930cf3" />
